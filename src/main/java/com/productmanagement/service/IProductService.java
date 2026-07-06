package com.productmanagement.service;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.Product;
import java.util.List;

public interface IProductService {
    // Các thao tác CRUD ném ra lỗi nếu vi phạm luật
    void addNewProduct(Product product) throws BaseManagementException;
    void updateProduct(String id, Product product) throws BaseManagementException;
    void deleteProduct(String id) throws BaseManagementException;
    Product getProductById(String id) throws BaseManagementException;
    List<Product> getAllProducts();

    // Thao tác nghiệp vụ riêng: Hiển thị hàng giảm giá
    void displayDiscountedProducts();
}