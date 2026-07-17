package com.productmanagement.service;

import com.productmanagement.model.Order;
import java.util.List;

public interface IOrderService {
    void add(Order item);
    void delete(String id);
    Order findById(String id);
    List<Order> findAll();
    void saveData();

    Order createNewOrder(String orderId);
    void addItemToOrder(Order order, String productId, int quantity);
    void checkoutOrder(Order order);
    void displayOrderHistory();
}