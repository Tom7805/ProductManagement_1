package com.productmanagement.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class Order implements Serializable {
    private String orderId;
    private LocalDateTime orderDate;
    private List<OrderItem> items;

    public Order(String orderId){
        this.orderId = orderId;
        this.orderDate = LocalDateTime.now();
        this.items = new ArrayList<>();
    }


    //Hàm thêm sản phẩm
    public void addItem(OrderItem item){
        this.items.add(item);
    }
    //Hàm tính tổng sản phẩm
    public double calculateTotal(){
        double total = 0;
        for(OrderItem item : items){
            total += item.getTotalPrice();
        }
        return total;
    }

    public String getOrderId(){
        return orderId;
    }
    public LocalDateTime getOrderDate(){
        return orderDate;
    }
    public List<OrderItem> getItems(){
        return items;
    }


}
//Đại diện hóa đơn bán hàng tổng thể
//LocalDateTime là một Class thuộc bộ thư viện thời gian hiện đại (java.time) tích hợp Local Date và Local Time
//private List<OrderItem> items; : kết hợp giữa collection và generics(định kiểu tổng quát)
//<OrderItem>: chỉ đc chứa các chi tiết đơn hàng(định kiểu cụ thể)

// 1 Order(hóa đơn) là 1 danh sách chứa nhiều OrderItem