package com.productmanagement.service;

import com.productmanagement.exception.*;
import com.productmanagement.model.*;
import com.productmanagement.repository.IRepository;
import com.productmanagement.util.FileHandler;

import java.util.List;

public class StoreServiceImpl implements IStoreService {
    private IRepository<Product> productRepository;
    private IRepository<Order> orderRepository;

    // Tên file lưu trữ trên ổ cứng
    private static final String PRODUCT_FILE = "products.dat";
    private static final String SALES_FILE = "sales.dat";

    // Khởi tạo và Tiêm phụ thuộc (Dependency Injection)
    public StoreServiceImpl(IRepository<Product> productRepo, IRepository<Order> orderRepo) {
        this.productRepository = productRepo;
        this.orderRepository = orderRepo;
    }

    // ===============================================
    // QUẢN LÝ SẢN PHẨM (CRUD)
    // ===============================================
    @Override
    public void addNewProduct(Product product) throws BaseManagementException {
        if (productRepository.findById(product.getId()) != null) {
            throw new BaseManagementException("Lỗi: Mã sản phẩm đã tồn tại!");
        }
        productRepository.add(product.getId(), product);
        saveSystemData();
    }

    @Override
    public void deleteProduct(String id) throws BaseManagementException {
        if (productRepository.findById(id) == null) {
            throw new BaseManagementException("Lỗi: Không tìm thấy sản phẩm để xóa!");
        }
        productRepository.delete(id);
        saveSystemData();
    }

    @Override
    public void updateProductPrice(String id, double newPrice) throws BaseManagementException {
        Product p = productRepository.findById(id);
        if (p == null) {
            throw new BaseManagementException("Lỗi: Không tìm thấy sản phẩm!");
        }
        if (newPrice < 0) {
            throw new BaseManagementException("Lỗi: Giá mới không được âm!");
        }
        p.setBasePrice(newPrice);
        // Ghi đè sản phẩm mới vào Map
        productRepository.add(id, p);
        saveSystemData();
    }

    @Override
    public Product getProductById(String id) throws BaseManagementException {
        Product p = productRepository.findById(id);
        if (p == null) throw new BaseManagementException("Không tìm thấy sản phẩm!");
        return p;
    }

    @Override
    public void searchProductByName(String keyword) {
        List<Product> products = productRepository.findAll();
        boolean found = false;
        System.out.println("\n--- KẾT QUẢ TÌM KIẾM CHO: '" + keyword + "' ---");
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                p.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy sản phẩm nào phù hợp.");
    }

    // ===============================================
    // HIỂN THỊ KHO HÀNG (MENU CON)
    // ===============================================
    @Override
    public void displayAllProducts() {
        if (productRepository.findAll().isEmpty()) {
            System.out.println("Kho trống!"); return;
        }
        for (Product p : productRepository.findAll()) p.displayInfo();
    }

    @Override
    public void displayPhysicalProducts() {
        for (Product p : productRepository.findAll()) {
            if (p instanceof PhysicalProduct) p.displayInfo();
        }
    }

    @Override
    public void displayDigitalProducts() {
        for (Product p : productRepository.findAll()) {
            if (p instanceof DigitalProduct) p.displayInfo();
        }
    }

    @Override
    public void displayDiscountedProducts() {
        boolean found = false;
        System.out.println("\nDANH SÁCH SẢN PHẨM ĐANG GIẢM GIÁ 30%:");

        for (Product p : productRepository.findAll()) {
            if (p instanceof DigitalProduct) {
                DigitalProduct dp = (DigitalProduct) p;
                double discountAmt = dp.calculateDiscount();

                if (discountAmt > 0) {
                    double finalPrice = dp.getBasePrice() - discountAmt;
                    System.out.printf("ID: %-8s | Tên: %-20s | Giá gốc: %,.0f | Giá sau giảm: %,.0f | HSD: %s (Số)\n",
                            dp.getId(), dp.getName(), dp.getBasePrice(), finalPrice, dp.getExpiryDate().toString());
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Không có sản phẩm nào đạt điều kiện giảm giá.");
        }
    }

    // ===============================================
    // QUẢN LÝ BÁN HÀNG VÀ HÓA ĐƠN
    // ===============================================
    @Override
    public Order createNewOrder(String orderId) throws BaseManagementException {
        if (orderRepository.findById(orderId) != null) throw new BaseManagementException("Mã Hóa đơn đã tồn tại!");
        return new Order(orderId);
    }

    @Override
    public void addItemToOrder(Order order, String productId, int quantity) throws BaseManagementException {
        Product p = getProductById(productId);
        if (quantity <= 0) throw new BaseManagementException("Số lượng phải > 0");
        order.addItem(new OrderItem(p, quantity));
    }

    @Override
    public void checkoutOrder(Order order) throws BaseManagementException {
        if (order.getItems().isEmpty()) throw new BaseManagementException("Hóa đơn trống!");

        // Thêm hóa đơn vào kho
        orderRepository.add(order.getOrderId(), order);
        System.out.println("Thanh toán thành công! Tổng: " + order.calculateTotal());

        // Tự động lưu hệ thống ngay sau mỗi lần bán hàng thành công
        saveSystemData();
    }

    @Override
    public void displayOrderHistory() {
        if (orderRepository.findAll().isEmpty()) {
            System.out.println("Chưa có giao dịch nào.");
            return;
        }
        for (Order o : orderRepository.findAll()) o.displayOrderInfo();
    }

    // ===============================================
    // LƯU TRỮ FILE NHỊ PHÂN
    // ===============================================
    @Override
    public void saveSystemData() {
        try {
            FileHandler.writeDataToFile(PRODUCT_FILE, productRepository.getDataStore());
            FileHandler.writeDataToFile(SALES_FILE, orderRepository.getDataStore());
        } catch (Exception e) {
            System.err.println("Lỗi khi lưu dữ liệu hệ thống: " + e.getMessage());
        }
    }
}