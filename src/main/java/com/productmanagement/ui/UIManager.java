package com.productmanagement.ui;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.DigitalProduct;
import com.productmanagement.model.PhysicalProduct;
import com.productmanagement.model.Order;
import com.productmanagement.service.IStoreService;

import java.time.LocalDate;
import java.util.Scanner;

public class UIManager {
    private IStoreService storeService;
    private Scanner scanner;

    public UIManager(IStoreService storeService) {
        this.storeService = storeService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ SIÊU THỊ =========");
            System.out.println("1. Quản lý Sản phẩm (Thêm / Sửa / Xóa)");
            System.out.println("2. Tìm kiếm Sản phẩm");
            System.out.println("3. Quản lý Hiển thị kho hàng");
            System.out.println("4. Bán hàng (Tạo hóa đơn)");
            System.out.println("5. Lịch sử Giao dịch");
            System.out.println("0. Lưu dữ liệu & Thoát");

            int choice = inputInt("Chọn chức năng (0-5): ");

            try {
                switch (choice) {
                    case 1: manageProductsMenu(); break;
                    case 2: searchProduct(); break;
                    case 3: displayProductsMenu(); break;
                    case 4: processCheckout(); break;
                    case 5: storeService.displayOrderHistory(); break;
                    case 0:
                        storeService.saveSystemData();
                        System.out.println("Đã lưu toàn bộ dữ liệu. Tạm biệt!");
                        return;
                    default: System.err.println("Vui lòng chọn từ 0 đến 5!");
                }
            } catch (Exception e) {
                System.err.println("Lỗi hệ thống: " + e.getMessage());
            }
        }
    }

    private void manageProductsMenu() {
        while (true) {
            System.out.println("\n--- THAO TÁC SẢN PHẨM ---");
            System.out.println("1. Thêm Sản phẩm Vật lý");
            System.out.println("2. Thêm Sản phẩm Số");
            System.out.println("3. Cập nhật giá Sản phẩm");
            System.out.println("4. Xóa Sản phẩm");
            System.out.println("0. Quay lại");

            int choice = inputInt("Chọn (0-4): ");
            try {
                switch (choice) {
                    case 1: addPhysicalProduct(); break;
                    case 2: addDigitalProduct(); break;
                    case 3: updateProduct(); break;
                    case 4: deleteProduct(); break;
                    case 0: return;
                    default: System.err.println("Sai lựa chọn!");
                }
            } catch (BaseManagementException e) {
                System.err.println(e.getMessage());
            }
        }
    }

    private void displayProductsMenu() {
        while (true) {
            System.out.println("\n--- TÙY CHỌN HIỂN THỊ ---");
            System.out.println("1. Tất cả sản phẩm");
            System.out.println("2. Sản phẩm Vật lý");
            System.out.println("3. Sản phẩm Số");
            System.out.println("4. Hàng cận hạn (Giảm giá)");
            System.out.println("0. Quay lại");

            int choice = inputInt("Chọn (0-4): ");
            switch (choice) {
                case 1: storeService.displayAllProducts(); break;
                case 2: storeService.displayPhysicalProducts(); break;
                case 3: storeService.displayDigitalProducts(); break;
                case 4: storeService.displayDiscountedProducts(); break;
                case 0: return;
                default: System.err.println("Sai lựa chọn!");
            }
        }
    }

    private void addPhysicalProduct() throws BaseManagementException {
        String id = getValidNewId();
        String name = inputString("Nhập Tên sản phẩm: ");
        double price = inputDouble("Nhập Giá gốc: ");
        int warranty = inputInt("Nhập Số tháng bảo hành: ");
        storeService.addNewProduct(new PhysicalProduct(id, name, price, warranty));
        System.out.println("-> Thêm thành công!");
    }

    private void addDigitalProduct() throws BaseManagementException {
        String id = getValidNewId();
        String name = inputString("Nhập Tên sản phẩm: ");
        double price = inputDouble("Nhập Giá gốc: ");
        int days = inputInt("Số ngày hết hạn: ");
        storeService.addNewProduct(new DigitalProduct(id, name, price, LocalDate.now().plusDays(days)));
        System.out.println("-> Thêm thành công!");
    }

    private void updateProduct() throws BaseManagementException {
        String id = inputString("Nhập ID sản phẩm cần sửa: ");
        double newPrice = inputDouble("Nhập Giá mới: ");
        storeService.updateProductPrice(id, newPrice);
        System.out.println("-> Cập nhật giá thành công!");
    }

    private void deleteProduct() throws BaseManagementException {
        String id = inputString("Nhập ID sản phẩm cần xóa: ");
        storeService.deleteProduct(id);
        System.out.println("-> Đã xóa sản phẩm khỏi kho!");
    }

    private void searchProduct() {
        String keyword = inputString("Nhập Tên sản phẩm cần tìm: ");
        storeService.searchProductByName(keyword);
    }

    private void processCheckout() {
        System.out.println("\n--- TẠO HÓA ĐƠN ---");
        String orderId = inputString("Nhập Mã Hóa Đơn: ");
        try {
            Order order = storeService.createNewOrder(orderId);
            while (true) {
                String pId = inputString("Nhập ID Sản phẩm (Gõ 'DONE' để chốt): ");
                if (pId.equalsIgnoreCase("DONE")) break;
                int qty = inputInt("Số lượng: ");
                try {
                    storeService.addItemToOrder(order, pId, qty);
                    System.out.println("-> Đã thêm vào giỏ.");
                } catch (BaseManagementException e) {
                    System.err.println(e.getMessage());
                }
            }
            storeService.checkoutOrder(order);
        } catch (BaseManagementException e) {
            System.err.println(e.getMessage());
        }
    }

    private String getValidNewId() {
        while (true) {
            String id = inputString("Nhập ID Sản phẩm: ");
            try {
                storeService.getProductById(id);
                System.err.println("Lỗi: Mã sản phẩm đã tồn tại!");
            } catch (BaseManagementException e) {
                return id;
            }
        }
    }

    private String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = scanner.nextLine().trim();
            if (!val.isEmpty()) return val;
            System.err.println("Không được để trống!");
        }
    }

    private double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(scanner.nextLine());
                if (val >= 0) return val;
                System.err.println("Giá trị không được âm!");
            } catch (Exception e) {
                System.err.println("Chỉ được nhập số!");
            }
        }
    }

    private int inputInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(scanner.nextLine());
                if (val >= 0) return val;
                System.err.println("Không được âm!");
            } catch (Exception e) {
                System.err.println("Chỉ được nhập số nguyên!");
            }
        }
    }
}