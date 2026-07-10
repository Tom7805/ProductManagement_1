package com.productmanagement.model;

public class PhysicalProduct extends Product {
    private static final long serialVersionUID = 1L;

    private int warrantyMonths;

    public PhysicalProduct(String id, String name, double basePrice, int warrantyMonths) {
        super(id, name, basePrice);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }

    @Override
    public void displayInfo() {
        System.out.printf("ID: %-8s | Tên: %-20s | Giá gốc: %,.0f | Bảo hành: %d tháng (Vật lý)\n",
                getId(), getName(), getBasePrice(), warrantyMonths);
    }
}