package com.productmanagement.service;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.Order;

public interface IOrderService {
    Order createNewOrder(String orderId);
    void addItemToOrder(Order order, String productId, int quantity) throws BaseManagementException;
    void checkoutOrder(Order order) throws BaseManagementException;
    void displayOrderHistory();
}