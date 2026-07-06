package com.productmanagement.ui;

import com.productmanagement.model.Order;
import com.productmanagement.model.Product;
import com.productmanagement.repository.GenericRepository;
import com.productmanagement.repository.IRepository;
import com.productmanagement.service.IOrderService;
import com.productmanagement.service.IProductService;
import com.productmanagement.service.OrderServiceImpl;
import com.productmanagement.service.ProductServiceImpl;
import com.productmanagement.util.FileHandler;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. KHỞI TẠO KHO
            IRepository<Product> productRepo = new GenericRepository<>();
            IRepository<Order> orderRepo = new GenericRepository<>();

            // 2. NẠP DỮ LIỆU TỪ Ổ CỨNG VÀO KHO (Nếu có)
            Map<String, Product> savedProducts = FileHandler.readDataFromFile("products.dat");
            if (savedProducts != null) {
                productRepo.setDataStore(savedProducts);
            }

            Map<String, Order> savedOrders = FileHandler.readDataFromFile("sales.dat");
            if (savedOrders != null) {
                orderRepo.setDataStore(savedOrders);
            }

            // 3. KHỞI TẠO SERVICE (Tiêm Kho vào)
            IProductService productService = new ProductServiceImpl(productRepo);
            IOrderService orderService = new OrderServiceImpl(orderRepo, productService);

            // 4. KHỞI TẠO GIAO DIỆN (Tiêm Service vào)
            UIManager uiManager = new UIManager(productService, orderService);

            // 5. BẬT HỆ THỐNG
            uiManager.start();

            // 6. LƯU LẠI DANH MỤC SẢN PHẨM TRƯỚC KHI TẮT HẲN APP (Hóa đơn đã tự lưu lúc thanh toán rồi)
            FileHandler.writeDataToFile("products.dat", productRepo.getDataStore());

        } catch (Exception e) {
            System.err.println("Lỗi nghiêm trọng khi khởi động hệ thống: " + e.getMessage());
            e.printStackTrace();
        }
    }
}