package com.productmanagement.model;

import java.io.Serializable;
public class PhysicalProduct extends Product implements Serializable{
    private int warrantyMonths;

    public PhysicalProduct(String id, String name, double basePrice, int warrantyMonths) {
        super(id, name, basePrice);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMoths(){
        return warrantyMonths;
    }

    //Trả nợ cho hàm trừu tượng-tính đa hình xuất hiện(mỗi lớp có cách tính giá cuối riêng)
    @Override
    public double getFinalPrice(){
        //Thuế VAT cố định là 10% trên giá gốc của sản phẩm
        return basePrice + (basePrice * 0.1);
    }

    @Override
    public String toString(){
        return super.toString() + " | Bảo hành: " + warrantyMonths + " tháng | Giá bán (+10% VAT): "+getFinalPrice();
    }
}
