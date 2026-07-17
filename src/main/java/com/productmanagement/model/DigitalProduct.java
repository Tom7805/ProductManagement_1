package com.productmanagement.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DigitalProduct extends Product implements IDiscountable {
    private static final long serialVersionUID = 1L;

    private LocalDate expiryDate;

    public DigitalProduct(String id, String name, double basePrice, LocalDate expiryDate) {
        super(id, name, basePrice);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    @Override
    public double calculateDiscount() {
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if (daysLeft >= 0 && daysLeft <= 7) {
            return getBasePrice() * 0.3;
        }
        return 0;
    }

    @Override
    public void displayInfo() {
        System.out.printf("ID: %-8s | Tên: %-20s | Giá gốc: %,.0f | HSD: %s (Số)\n",
                getId(), getName(), getBasePrice(), expiryDate.toString());
    }
}










/**
 * java.time.temporal.ChronoUnit; dùng để "gọi" một bộ công cụ chuyên đo lường khoảng cách thời gian của Java vào file code
 * ChronoUnit dịch nôm na là "Đơn vị thời gian".dòng lệnh này đóng vai trò cực kỳ quan trọng để giải quyết yêu cầu: "Nếu sản phẩm còn dưới 3 ngày là hết hạn thì giảm giá 30%"
 * - ChronoUnit: Gọi công cụ đo lường ra.
 * - .DAYS: Chỉ định cho Java biết rằng: "Hãy tính toán và trả kết quả cho tôi theo đơn vị là Số Ngày
 * - .between(A, B): Lệnh bắt đầu đo khoảng cách giữa mốc thời gian A (Ngày hôm nay - LocalDate.now()) và mốc thời gian B (Ngày hết hạn - expiryDate)
 */