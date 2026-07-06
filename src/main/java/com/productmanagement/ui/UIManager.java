package com.productmanagement.ui;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.DigitalProduct;
import com.productmanagement.model.PhysicalProduct;
import com.productmanagement.model.Order;
import com.productmanagement.service.IOrderService;
import com.productmanagement.service.IProductService;

import java.time.LocalDate;
import java.util.Scanner;

public class UIManager {
    private IProductService productService;
    private IOrderService orderService;
    private Scanner scanner;

    // Tiêm (Inject) các Service vào UI
    public UIManager(IProductService productService, IOrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ SẢN PHẨM =========");
            System.out.println("1. Thêm sản phẩm vật lý (Tai nghe, Laptop...)");
            System.out.println("2. Thêm sản phẩm số (Bản quyền, Khóa học...)");
            System.out.println("3. Bán hàng (Tạo hóa đơn mới)");
            System.out.println("4. Xem danh sách hàng giảm giá (Cận hạn)");
            System.out.println("5. Xem lịch sử giao dịch");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng (0-5): ");

            try {
                // Dùng Integer.parseInt(nextLine()) để xử lý triệt để lỗi trôi dòng của Scanner
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addPhysicalProduct();
                        break;
                    case 2:
                        addDigitalProduct();
                        break;
                    case 3:
                        processCheckout();
                        break;
                    case 4:
                        productService.displayDiscountedProducts();
                        break;
                    case 5:
                        orderService.displayOrderHistory();
                        break;
                    case 0:
                        System.out.println("Đang thoát hệ thống. Dữ liệu đã được lưu an toàn. Tạm biệt!");
                        return;
                    default:
                        System.err.println("[LỖI] Vui lòng chọn số từ 0 đến 5!");
                }
            } catch (NumberFormatException e) {
                System.err.println("[LỖI] Bạn phải nhập vào một số nguyên hợp lệ!");
            } catch (BaseManagementException e) {
                // Hứng toàn bộ lỗi nghiệp vụ (Trùng ID, Giá âm, Hết hàng...) và in chữ ĐỎ (System.err)
                System.err.println(e.getMessage());
            } catch (Exception e) {
                System.err.println("[LỖI HỆ THỐNG KHÔNG XÁC ĐỊNH] " + e.getMessage());
            }
        }
    }

    private void addPhysicalProduct() throws BaseManagementException {
        System.out.print("Nhập ID Sản phẩm: ");
        String id = scanner.nextLine();
        System.out.print("Nhập Tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập Giá gốc: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập Số tháng bảo hành: ");
        int warranty = Integer.parseInt(scanner.nextLine());

        PhysicalProduct p = new PhysicalProduct(id, name, price, warranty);
        productService.addNewProduct(p);
        System.out.println("-> Đã thêm Sản phẩm vật lý thành công!");
    }

    private void addDigitalProduct() throws BaseManagementException {
        System.out.print("Nhập ID Sản phẩm: ");
        String id = scanner.nextLine();
        System.out.print("Nhập Tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập Giá gốc: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập số ngày nữa sẽ hết hạn (VD: 2): ");
        int daysToExpire = Integer.parseInt(scanner.nextLine());

        DigitalProduct d = new DigitalProduct(id, name, price, LocalDate.now().plusDays(daysToExpire));
        productService.addNewProduct(d);
        System.out.println("-> Đã thêm Sản phẩm số thành công!");
    }

    private void processCheckout() throws BaseManagementException {
        System.out.print("Nhập Mã Hóa Đơn mới (VD: HD01): ");
        String orderId = scanner.nextLine();
        Order order = orderService.createNewOrder(orderId);

        while (true) {
            System.out.print("Nhập ID Sản phẩm khách mua (Hoặc gõ 'DONE' để thanh toán): ");
            String productId = scanner.nextLine();

            if (productId.equalsIgnoreCase("DONE")) {
                break;
            }

            System.out.print("Nhập số lượng: ");
            int qty = Integer.parseInt(scanner.nextLine());

            orderService.addItemToOrder(order, productId, qty);
        }

        // Gọi hàm thanh toán và lưu file
        orderService.checkoutOrder(order);
    }
}