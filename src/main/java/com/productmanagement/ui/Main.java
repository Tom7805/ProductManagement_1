package com.productmanagement.ui;

import com.productmanagement.model.Order;
import com.productmanagement.model.Product;
import com.productmanagement.repository.GenericRepository;
import com.productmanagement.repository.IRepository;
import com.productmanagement.service.IStoreService;
import com.productmanagement.service.StoreServiceImpl;
import com.productmanagement.util.FileHandler;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        IRepository<Product> productRepo = new GenericRepository<>();
        IRepository<Order> orderRepo = new GenericRepository<>();

        try {
            Map<String, Product> savedProducts = FileHandler.readDataFromFile("products.dat");
            if (savedProducts != null) productRepo.setDataStore(savedProducts);

            Map<String, Order> savedOrders = FileHandler.readDataFromFile("sales.dat");
            if (savedOrders != null) orderRepo.setDataStore(savedOrders);
        } catch (Exception e) {
            System.out.println("[HỆ THỐNG] Không có dữ liệu cũ. Bắt đầu phiên làm việc mới.");
        }

        IStoreService storeService = new StoreServiceImpl(productRepo, orderRepo);

        UIManager uiManager = new UIManager(storeService);
        uiManager.start();
    }
}