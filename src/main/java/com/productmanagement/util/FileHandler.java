package com.productmanagement.util;

import java.io.*;

public class FileHandler {

    // Hàm nén đối tượng và lưu xuống ổ cứng (Ghi file) - SERIALIZATION (Băm nhỏ Đối tượng trên RAM -> Nhị phân -> Ghi xuống Ổ cứng)
    public static <T> void writeDataToFile(String filePath, T data) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(data);
        }
    }

    // Hàm đọc dữ liệu từ ổ cứng nạp lại vào RAM (Đọc file) - DESERIALIZATION (Đọc Nhị phân từ Ổ cứng -> Ráp lại thành Đối tượng trên RAM)
    @SuppressWarnings("unchecked")
    public static <T> T readDataFromFile(String filePath) throws IOException, ClassNotFoundException {
        File file = new File(filePath);
        // Nếu file chưa tồn tại (lần đầu chạy phần mềm) hoặc file trống, trả về null để hệ thống tự tạo kho mới
        if (!file.exists() || file.length() == 0) {
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (T) ois.readObject();
        }
    }
}