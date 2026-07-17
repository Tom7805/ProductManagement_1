package com.productmanagement.service;

import com.productmanagement.model.*;
import com.productmanagement.repository.IGeneralRepository;
import com.productmanagement.util.FileHandler;
import java.util.List;

public class ProductServiceImpl implements IProductService {
    private IGeneralRepository<Product> productRepository;
    private static final String PRODUCT_FILE = "products.dat";

    public ProductServiceImpl(IGeneralRepository<Product> productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void add(Product item) {
        if (productRepository.findById(item.getId()) != null) {
            throw new RuntimeException("Lỗi: Mã sản phẩm đã tồn tại!");
        }
        productRepository.add(item.getId(), item);
        saveData();
    }

    @Override
    public void delete(String id) {
        if (productRepository.findById(id) == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy sản phẩm!");
        }
        productRepository.delete(id);
        saveData();
    }

    @Override
    public Product findById(String id) {
        Product p = productRepository.findById(id);
        if (p == null) {
            throw new RuntimeException("Không tìm thấy sản phẩm!");
        }
        return p;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public void saveData() {
        try {
            FileHandler.writeDataToFile(PRODUCT_FILE, productRepository.getDataStore());
        } catch (Exception e) {
            System.err.println("Lỗi lưu file: " + e.getMessage());
        }
    }

    @Override
    public void updateProduct(Product product) {
        if (product.getBasePrice() < 0) {
            throw new RuntimeException("Lỗi: Giá không được âm!");
        }
        // Ghi đè sản phẩm mới vào đúng vị trí ID cũ
        productRepository.update(product.getId(), product);
        saveData(); // Gọi Auto-save
    }

    @Override
    public void searchByName(String keyword) {
        boolean found = false;
        System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
        for (Product p : findAll()) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                p.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm.");
        }
    }

    @Override
    public void displayAllProducts() {
        if (findAll().isEmpty()) {
            System.out.println("Kho trống!");
            return;
        }
        for (Product p : findAll()) {
            p.displayInfo();
        }
    }

    @Override
    public void displayPhysicalProducts() {
        for (Product p : findAll()) {
            if (p instanceof PhysicalProduct) {
                p.displayInfo();
            }
        }
    }

    @Override
    public void displayDigitalProducts() {
        for (Product p : findAll()) {
            if (p instanceof DigitalProduct) {
                p.displayInfo();
            }
        }
    }

    @Override
    public void displayDiscountedProducts() {
        System.out.println("\nDANH SÁCH GIẢM GIÁ 30%:");
        for (Product p : findAll()) {
            if (p instanceof DigitalProduct) {
                double discount = ((DigitalProduct) p).calculateDiscount();
                if (discount > 0) {
                    System.out.printf("ID: %-8s | Tên: %-20s | Giá sau giảm: %,.0f\n",
                            p.getId(), p.getName(), p.getBasePrice() - discount);
                }
            }
        }
    }
}