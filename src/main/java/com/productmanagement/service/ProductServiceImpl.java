package com.productmanagement.service;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.exception.DuplicateIdException;
import com.productmanagement.exception.ProductNotFoundException;
import com.productmanagement.model.DigitalProduct;
import com.productmanagement.model.Product;
import com.productmanagement.repository.IRepository;

import java.util.List;

public class ProductServiceImpl implements IProductService {

    // Tiêm (Inject) Thủ kho vào để Service sai vảo
    private IRepository<Product> productRepository;

    public ProductServiceImpl(IRepository<Product> productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void addNewProduct(Product product) throws BaseManagementException {
        // LUẬT 1: Chặn ID trùng lặp
        if (productRepository.findById(product.getId()) != null) {
            throw new DuplicateIdException("Lỗi: Mã sản phẩm '" + product.getId() + "' đã tồn tại trong hệ thống!");
        }

        // LUẬT 2: Chặn giá bán âm
        if (product.getBasePrice() < 0) {
            throw new BaseManagementException("Lỗi: Giá sản phẩm không được nhỏ hơn 0!");
        }

        // Nếu qua hết các vòng kiểm duyệt, ra lệnh cho Thủ kho lưu lại
        productRepository.add(product.getId(), product);
    }

    @Override
    public void updateProduct(String id, Product product) throws BaseManagementException {
        if (productRepository.findById(id) == null) {
            throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm có mã '" + id + "' để cập nhật!");
        }
        if (product.getBasePrice() < 0) {
            throw new BaseManagementException("Lỗi: Giá sản phẩm không được nhỏ hơn 0!");
        }
        productRepository.update(id, product);
    }

    @Override
    public void deleteProduct(String id) throws BaseManagementException {
        if (productRepository.findById(id) == null) {
            throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm có mã '" + id + "' để xóa!");
        }
        productRepository.delete(id);
    }

    @Override
    public Product getProductById(String id) throws BaseManagementException {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm có mã '" + id + "'!");
        }
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public void displayDiscountedProducts() {
        List<Product> products = productRepository.findAll();
        boolean found = false;

        System.out.println("\n--- DANH SÁCH SẢN PHẨM SỐ CẬN HẠN (ĐANG GIẢM GIÁ 30%) ---");
        for (Product p : products) {
            // Toán tử 'instanceof' dùng để ép kiểu, chỉ lọc ra những anh là Sản phẩm số
            if (p instanceof DigitalProduct) {
                DigitalProduct dp = (DigitalProduct) p;

                // Hàm calculateDiscount() bên Model đã dùng ChronoUnit tính ngày rồi.
                // Nếu nó trả về > 0 nghĩa là đang cận hạn.
                if (dp.calculateDiscount() > 0) {
                    System.out.println(dp.toString());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Hiện không có sản phẩm số nào đang chạy chương trình giảm giá.");
        }
    }
}