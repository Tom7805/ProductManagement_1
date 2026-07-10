package com.productmanagement.service;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.Order;
import com.productmanagement.model.Product;

public interface IStoreService {
    // --- CRUD SẢN PHẨM ---
    void addNewProduct(Product product) throws BaseManagementException;
    void deleteProduct(String id) throws BaseManagementException;
    void updateProductPrice(String id, double newPrice) throws BaseManagementException;
    Product getProductById(String id) throws BaseManagementException;
    void searchProductByName(String keyword);

    // --- HIỂN THỊ KHO HÀNG ---
    void displayAllProducts();
    void displayPhysicalProducts();
    void displayDigitalProducts();
    void displayDiscountedProducts();

    // --- BÁN HÀNG & HÓA ĐƠN ---
    Order createNewOrder(String orderId) throws BaseManagementException;
    void addItemToOrder(Order order, String productId, int quantity) throws BaseManagementException;
    void checkoutOrder(Order order) throws BaseManagementException;
    void displayOrderHistory();

    // --- LƯU TRỮ ---
    void saveSystemData();
}