package com.productmanagement.model;

import java.io.Serializable;

public class OrderItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}









/**
 * Quản lý từng mục(từng sản phẩm) trong giỏ hàng để phục vụ việc tính toán tổng tiền dựa trên tính đa hình (Polymorphism)
 * private Product product; : là một thuộc tính(tức một sản phẩm cụ thể) có kiểu dữ lệu chính là lớp cha Product luôn
 * điều này rấttieenjnj lợi(thay vì phải lưu rời rạc String id, String name, double basePrice ta bên đối tượng cha Product nhét vào đây)
 * ->1 sản phẩm đã chứa tất cả thông tin cần thiết của nó ko cần khai báo rườm rà thêm(mối quan hệ has-a (bao gồm-chứa đựn-include)
 */

/**
 * 1 OrderItem đại diện cho 1 sản phẩm đi kèm số lượng mua của sản phẩm đó
 */