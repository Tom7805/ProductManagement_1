package com.productmanagement.ui;

import com.productmanagement.model.DigitalProduct;
import com.productmanagement.model.Order;
import com.productmanagement.model.PhysicalProduct;
import com.productmanagement.model.Product;
import com.productmanagement.service.IOrderService;
import com.productmanagement.service.IProductService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class UIManager {
    private IProductService productService;
    private IOrderService orderService;
    private Scanner scanner;

    public UIManager(IProductService productService, IOrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("    HỆ THỐNG QUẢN LÝ SIÊU THỊ ");
            System.out.println("====================================");
            System.out.println("1. Thêm Sản phẩm mới vào kho");
            System.out.println("2. Cập nhật thông tin Sản phẩm");
            System.out.println("3. Xóa Sản phẩm khỏi kho");
            System.out.println("4. Tìm kiếm Sản phẩm theo Tên");
            System.out.println("5. Hiển thị Danh sách Sản phẩm");
            System.out.println("6. Quét hàng cận hạn (Giảm giá 30%)");
            System.out.println("7. Bán hàng (Tạo Hóa đơn & Thanh toán)");
            System.out.println("8. Xem Lịch sử Giao dịch");
            System.out.println("0. Lưu dữ liệu & Thoát phần mềm");
            System.out.println("======================================");

            int choice = inputInt("Mời bạn chọn chức năng (0-8): ");

            try {
                switch (choice) {
                    case 1:
                        handleAddProduct();
                        break;
                    case 2:
                        handleUpdateProduct();
                        break;
                    case 3:
                        handleDeleteProduct();
                        break;
                    case 4:
                        handleSearchProduct();
                        break;
                    case 5:
                        productService.displayAllProducts();
                        break;
                    case 6:
                        productService.displayDiscountedProducts();
                        break;
                    case 7:
                        handleCheckout();
                        break;
                    case 8:
                        orderService.displayOrderHistory();
                        break;
                    case 0:
                        System.out.println("Đang lưu dữ liệu xuống ổ cứng...");
                        productService.saveData();
                        orderService.saveData();
                        System.out.println("Đã lưu dữ liệu. Tạm biệt!");
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại!");
                }
            } catch (RuntimeException e) {
                System.err.println("\n[LỖI NGHIỆP VỤ] " + e.getMessage());
            }
        }
    }

    // ==========================================
    // CÁC HÀM XỬ LÝ CHỨC NĂNG (ROUTING)
    // ==========================================

    private void handleAddProduct() {
        System.out.println("\n--- THÊM SẢN PHẨM MỚI ---");
        System.out.println("1. Sản phẩm Vật lý (Có Bảo hành)");
        System.out.println("2. Sản phẩm Số (Có Hạn sử dụng)");
        int type = inputInt("Chọn loại sản phẩm (1 hoặc 2): ");

        if (type != 1 && type != 2) {
            System.out.println("Loại sản phẩm không hợp lệ!");
            return;
        }

        String id = inputString("Nhập Mã sản phẩm (ID): ");
        String name = inputString("Nhập Tên sản phẩm: ");
        double price = inputDouble("Nhập Giá gốc: ");

        if (type == 1) {
            int warranty = inputInt("Nhập Số tháng bảo hành: ");
            PhysicalProduct pp = new PhysicalProduct(id, name, price, warranty);
            productService.add(pp);
            System.out.println("-> Thêm sản phẩm thành công!");
        } else {
            String expiryDateStr = inputString("Nhập Ngày hết hạn (YYYY-MM-DD): ");
            try {
                // Parse String sang LocalDate để truyền vào Model
                LocalDate expiryDate = LocalDate.parse(expiryDateStr);
                DigitalProduct dp = new DigitalProduct(id, name, price, expiryDate);
                productService.add(dp);
                System.out.println("-> Thêm sản phẩm thành công!");
            } catch (DateTimeParseException e) {
                System.err.println("[LỖI] Định dạng ngày không hợp lệ. Vui lòng nhập theo chuẩn YYYY-MM-DD (Ví dụ: 2026-12-31).");
            }
        }
    }

    private void handleUpdateProduct() {
        System.out.println("\n--- CẬP NHẬT THÔNG TIN SẢN PHẨM ---");
        String id = inputString("Nhập ID Sản phẩm cần cập nhật: ");

        // 1. Kêu Service tìm hàng. Nếu không có, nó sẽ tự ném lỗi RuntimeException và văng ra ngoài menu
        Product p = productService.findById(id);

        // 2. In thông tin cũ cho người dùng xem
        System.out.println("Thông tin hiện tại:");
        p.displayInfo();

        // 3. Cho phép nhập thông tin mới
        System.out.println("\nNhập thông tin mới:");
        String newName = inputString("Nhập Tên mới: ");
        double newPrice = inputDouble("Nhập Giá mới: ");

        // 4. Cập nhật các thông tin cơ bản
        p.setName(newName);
        p.setBasePrice(newPrice);

        // 5. ÉP KIỂU ĐA HÌNH: Kiểm tra loại sản phẩm để hỏi câu hỏi đặc thù
        if (p instanceof PhysicalProduct) {
            int newWarranty = inputInt("Nhập Số tháng bảo hành mới: ");
            ((PhysicalProduct) p).setWarrantyMonths(newWarranty); // Ép kiểu xuống con để dùng hàm setWarranty

        } else if (p instanceof DigitalProduct) {
            String newExpiryStr = inputString("Nhập Ngày hết hạn mới (YYYY-MM-DD): ");
            try {
                LocalDate newExpiry = LocalDate.parse(newExpiryStr);
                ((DigitalProduct) p).setExpiryDate(newExpiry); // Ép kiểu xuống con để dùng hàm setExpiry
            } catch (DateTimeParseException e) {
                // Nếu người dùng gõ sai ngày, ném lỗi để hệ thống quay về Menu chính
                throw new RuntimeException("Định dạng ngày không hợp lệ. Cập nhật thất bại!");
            }
        }

        // 6. Quăng sản phẩm đã độ chế xong xuống Service để lưu xuống ổ cứng
        productService.updateProduct(p);
        System.out.println("-> Cập nhật sản phẩm thành công!");
    }

    private void handleDeleteProduct() {
        System.out.println("\n--- XÓA SẢN PHẨM ---");
        String id = inputString("Nhập ID Sản phẩm cần xóa: ");
        productService.delete(id);
        System.out.println("-> Xóa sản phẩm thành công!");
    }

    private void handleSearchProduct() {
        System.out.println("\n--- TÌM KIẾM SẢN PHẨM ---");
        String keyword = inputString("Nhập tên (hoặc một phần tên) cần tìm: ");
        productService.searchByName(keyword);
    }

    private void handleCheckout() {
        System.out.println("\n--- TẠO HÓA ĐƠN MỚI ---");
        String orderId = inputString("Nhập Mã Hóa đơn (VD: HD01): ");

        // 1. Tạo một cái giỏ hàng rỗng
        Order currentOrder = orderService.createNewOrder(orderId);

        // 2. Vòng lặp cho khách hàng
        System.out.println("(Gõ 'DONE' tại ô Mã Sản phẩm để chốt đơn)");
        while (true) {
            String productId = inputString("\nNhập Mã Sản phẩm: ");
            if (productId.equalsIgnoreCase("DONE")) {
                break;
            }

            int quantity = inputInt("Nhập số lượng: ");
            try {
                orderService.addItemToOrder(currentOrder, productId, quantity);
                System.out.println("-> Đã thêm vào giỏ!");
            } catch (RuntimeException e) {
                System.err.println("[LỖI] " + e.getMessage());
            }
        }

        // 3. Tiến hành tính tiền và lưu hóa đơn
        orderService.checkoutOrder(currentOrder);
    }

    // ==========================================
    // THƯ VIỆN LÁ CHẮN NHẬP LIỆU (CHỐNG TRÔI LỆNH)
    // ==========================================

    private String inputString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        while (input.isEmpty()) {
            System.out.print("Không được để trống. Vui lòng nhập lại: ");
            input = scanner.nextLine().trim();
        }
        return input;
    }

    private int inputInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    private double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số thực hợp lệ!");
            }
        }
    }
}