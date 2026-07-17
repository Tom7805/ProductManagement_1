package com.productmanagement.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Order implements Serializable {
    private static final long serialVersionUID = 1L;

    private String orderId;
    private List<OrderItem> items;

    public Order(String orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public String getOrderId() { return orderId; }
    public List<OrderItem> getItems() { return items; }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            double currentPrice = item.getProduct().getBasePrice();
            if (item.getProduct() instanceof DigitalProduct) {
                currentPrice -= ((DigitalProduct) item.getProduct()).calculateDiscount();
            }
            total += currentPrice * item.getQuantity();
        }
        return total;
    }

    public void displayOrderInfo() {
        System.out.println("=== HÓA ĐƠN MÃ: " + orderId + " ===");
        if (items.isEmpty()) {
            System.out.println("Hóa đơn trống.");
        } else {
            for (OrderItem item : items) {
                double currentPrice = item.getProduct().getBasePrice();
                if (item.getProduct() instanceof DigitalProduct) {
                    currentPrice -= ((DigitalProduct) item.getProduct()).calculateDiscount();
                }
                System.out.printf("- %-15s | SL: %-3d | Tạm tính: %,.0f\n",
                        item.getProduct().getName(), item.getQuantity(), (currentPrice * item.getQuantity()));
            }
        }
        System.out.printf(">>> TỔNG THÀNH TIỀN: %,.0f\n", calculateTotal());
        System.out.println("=================================\n");
    }
}







//Đại diện hóa đơn bán hàng tổng thể
//LocalDateTime là một Class thuộc bộ thư viện thời gian hiện đại (java.time) tích hợp Local Date và Local Time
//private List<OrderItem> items; : kết hợp giữa collection và generics(định kiểu tổng quát)
//<OrderItem>: chỉ đc chứa các chi tiết đơn hàng(định kiểu cụ thể)

// 1 Order(hóa đơn) là 1 danh sách chứa nhiều OrderItem