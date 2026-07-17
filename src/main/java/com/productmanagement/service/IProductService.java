package com.productmanagement.service;

import com.productmanagement.model.Product;
import java.util.List;

public interface IProductService {
    void add(Product item);
    void delete(String id);
    Product findById(String id);
    List<Product> findAll();
    void saveData();

    void updateProduct(Product product);    void searchByName(String keyword);
    void displayAllProducts();
    void displayPhysicalProducts();
    void displayDigitalProducts();
    void displayDiscountedProducts();
}