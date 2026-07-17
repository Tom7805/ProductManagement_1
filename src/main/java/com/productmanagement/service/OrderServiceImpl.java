package com.productmanagement.service;

import com.productmanagement.model.*;
import com.productmanagement.repository.IGeneralRepository;
import com.productmanagement.util.FileHandler;
import java.util.List;

public class OrderServiceImpl implements IOrderService {
    private IGeneralRepository<Order> orderRepository;
    private IProductService productService;
    private static final String SALES_FILE = "sales.dat";

    public OrderServiceImpl(IGeneralRepository<Order> orderRepository, IProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    @Override
    public void add(Order item) {
        if (orderRepository.findById(item.getOrderId()) != null) {
            throw new RuntimeException("Mã hóa đơn tồn tại!");
        }
        orderRepository.add(item.getOrderId(), item);
        saveData();
    }

    @Override
    public void delete(String id) {
        if (orderRepository.findById(id) == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy hóa đơn!");
        }
        orderRepository.delete(id);
        saveData();
    }

    @Override
    public Order findById(String id) {
        Order o = orderRepository.findById(id);
        if (o == null) {
            throw new RuntimeException("Không tìm thấy hóa đơn!");
        }
        return o;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public void saveData() {
        try {
            FileHandler.writeDataToFile(SALES_FILE, orderRepository.getDataStore());
        } catch (Exception e) {
            System.err.println("Lỗi lưu file hóa đơn: " + e.getMessage());
        }
    }

    @Override
    public Order createNewOrder(String orderId) {
        if (orderRepository.findById(orderId) != null) {
            throw new RuntimeException("Mã Hóa đơn đã tồn tại!");
        }
        return new Order(orderId);
    }

    @Override
    public void addItemToOrder(Order order, String productId, int quantity) {
        Product p = productService.findById(productId);
        if (quantity <= 0) {
            throw new RuntimeException("Số lượng phải > 0");
        }
        order.addItem(new OrderItem(p, quantity));
    }

    @Override
    public void checkoutOrder(Order order) {
        if (order.getItems().isEmpty()) {
            throw new RuntimeException("Hóa đơn trống!");
        }
        add(order);
        System.out.println("Thanh toán thành công! Tổng: " + order.calculateTotal());
    }

    @Override
    public void displayOrderHistory() {
        if (findAll().isEmpty()) {
            System.out.println("Chưa có giao dịch nào.");
            return;
        }
        for (Order o : findAll()) {
            o.displayOrderInfo();
        }
    }
}