package com.productmanagement.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class DigitalProduct extends Product implements IDiscountable, Serializable {
    private LocalDate expiryDate;

    public DigitalProduct(String id, String name, double basePrice, LocalDate expiryDate) {
        super(id, name, basePrice);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate(){
        return expiryDate;
    }

    //Thực hiện lời cam kết với Interface
    @Override
    public double calculateDiscount(){
        //Nếu sản phẩm còn dưới 3 ngày là hết hạn, giảm giá 30%
        long daysBetween = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if(daysBetween >= 0 && daysBetween <= 3){
            return basePrice * 0.3;
        }
        return 0;
    }
    //Trả nợ cho hàm trừu tượng (Abstract) - tính đa hình
    @Override
    public double getFinalPrice(){
        //Sản phẩm này không tính thuế VAT, chỉ áp dụng mã giảm giá
        return basePrice - calculateDiscount();
    }
    @Override
    public String toString(){
        return super.toString() + " | Hạn bản quyền: " + expiryDate + " | Giá bán: " + getFinalPrice();
    }

}
/**
 * java.time.temporal.ChronoUnit; dùng để "gọi" một bộ công cụ chuyên đo lường khoảng cách thời gian của Java vào file code
 * ChronoUnit dịch nôm na là "Đơn vị thời gian".dòng lệnh này đóng vai trò cực kỳ quan trọng để giải quyết yêu cầu: "Nếu sản phẩm còn dưới 3 ngày là hết hạn thì giảm giá 30%"
 * - ChronoUnit: Gọi công cụ đo lường ra.
 * - .DAYS: Chỉ định cho Java biết rằng: "Hãy tính toán và trả kết quả cho tôi theo đơn vị là Số Ngày
 * - .between(A, B): Lệnh bắt đầu đo khoảng cách giữa mốc thời gian A (Ngày hôm nay - LocalDate.now()) và mốc thời gian B (Ngày hết hạn - expiryDate)
 */