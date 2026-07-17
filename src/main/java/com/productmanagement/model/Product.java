package com.productmanagement.model;

import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public void displayInfo() {
        System.out.printf("ID: %-8s | Tên: %-20s | Giá gốc: %,.0f\n", id, name, basePrice);
    }
}














/**
 * import java.io.Serializable: dùng để gọi một interface có tên là Serializable(cho phép đối tượng(Product) có thể thực hiện quá trình tuần tự hóa
 * thao tác Serialization là việc chuyển dữ liệu thành mã nhị phân xuống cất giữ trong file
 * khi đọc file lên lại thì java làm ngược lại quá trình (Deserialization-giải tuần tự hóa) để chuyển mã nhị phân thành một đối tượng Product như ban ầu
 */

/**
 * 1. Tính Trừu tượng (Abstraction) - Kẻ đặt ra luật chơi
 * Đại diện: Abstract Class Product.
 * Vai trò: Bạn không bao giờ có thể tạo ra một món hàng chỉ có tên chung chung là "Sản phẩm". Nó phải là một thứ cụ thể. Vì vậy, lớp Product đóng vai trò
 * là một bản vẽ gốc, định nghĩa những thuộc tính mà bất kỳ món hàng nào cũng phải có (id, name, basePrice). Nó cũng ép buộc mọi lớp con bên dưới phải tự trả lời câu hỏi:
 * "Giá bán cuối cùng của mài tính như thế nào?" thông qua hàm trừu tượng getFinalPrice()
 */
