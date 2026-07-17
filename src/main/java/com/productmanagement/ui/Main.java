package com.productmanagement.ui;

import com.productmanagement.model.Order;
import com.productmanagement.model.Product;
import com.productmanagement.repository.GenericRepository;
import com.productmanagement.repository.IGeneralRepository;
import com.productmanagement.service.IOrderService;
import com.productmanagement.service.IProductService;
import com.productmanagement.service.OrderServiceImpl;
import com.productmanagement.service.ProductServiceImpl;
import com.productmanagement.util.FileHandler;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo 2 kho chứa theo khuôn mẫu Generic
        IGeneralRepository<Product> productRepo = new GenericRepository<>();
        IGeneralRepository<Order> orderRepo = new GenericRepository<>();

        // 2. Nạp dữ liệu cũ từ ổ cứng lên RAM
        try {
            Map<String, Product> savedProducts = FileHandler.readDataFromFile("products.dat");
            if (savedProducts != null) productRepo.setDataStore(savedProducts);

            Map<String, Order> savedOrders = FileHandler.readDataFromFile("sales.dat");
            if (savedOrders != null) orderRepo.setDataStore(savedOrders);
        } catch (Exception e) {
            System.out.println("[HỆ THỐNG] Không có dữ liệu cũ. Bắt đầu phiên làm việc mới.");
        }

        // 3. Khởi tạo 2 Quản lý (Service) riêng biệt
        IProductService productService = new ProductServiceImpl(productRepo);
        IOrderService orderService = new OrderServiceImpl(orderRepo, productService);

        // 4. Bơm cả 2 Quản lý vào Giao diện (UI)
        UIManager uiManager = new UIManager(productService, orderService);
        uiManager.start();
    }
}