package com.productmanagement.service;

import com.productmanagement.exception.BaseManagementException;
import com.productmanagement.model.Order;
import com.productmanagement.model.OrderItem;
import com.productmanagement.model.Product;
import com.productmanagement.repository.IRepository;
import com.productmanagement.util.FileHandler;

import java.io.IOException;
import java.util.List;

public class OrderServiceImpl implements IOrderService {

    private IRepository<Order> orderRepository;
    private IProductService productService;
    private final String FILE_PATH = "sales.dat"; // Tên file lưu hóa đơn

    // Tiêm (Inject) cả kho Hóa đơn lẫn người quản lý Sản phẩm vào đây
    public OrderServiceImpl(IRepository<Order> orderRepository, IProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    @Override
    public Order createNewOrder(String orderId) {
        return new Order(orderId);
    }

    @Override
    public void addItemToOrder(Order order, String productId, int quantity) throws BaseManagementException {
        if (quantity <= 0) {
            throw new BaseManagementException("Lỗi: Số lượng mua phải lớn hơn 0!");
        }

        // Nhờ ProductService tìm xem ID sản phẩm này có tồn tại không
        // Nếu không có, nó sẽ tự ném lỗi ProductNotFoundException chặn luôn tại đây
        Product product = productService.getProductById(productId);

        // Nếu có, đóng gói thành OrderItem và nhét vào giỏ hàng
        OrderItem item = new OrderItem(product, quantity);
        order.addItem(item);
        System.out.println("-> Đã thêm [" + quantity + "x " + product.getName() + "] vào giỏ hàng.");
    }

    @Override
    public void checkoutOrder(Order order) throws BaseManagementException {
        if (order.getItems().isEmpty()) {
            throw new BaseManagementException("Lỗi: Hóa đơn trống, không thể thanh toán!");
        }

        // TÍNH ĐA HÌNH KÍCH HOẠT: tự động biết cái nào tính VAT, cái nào trừ 30%
        double total = order.calculateTotal();
        System.out.println("-> TỔNG THANH TOÁN: " + total + " VNĐ");

        // Lưu hóa đơn vào kho RAM
        orderRepository.add(order.getOrderId(), order);

        // Ghi đồng bộ xuống ổ cứng
        try {
            // Lấy toàn bộ Map Hóa đơn nén xuống file
            FileHandler.writeDataToFile(FILE_PATH, orderRepository.getDataStore());
            System.out.println("-> Đã lưu hóa đơn thành công vào " + FILE_PATH);
        } catch (IOException e) {
            throw new BaseManagementException("Lỗi hệ thống khi lưu file: " + e.getMessage());
        }
    }

    @Override
    public void displayOrderHistory() {
        List<Order> orders = orderRepository.findAll();
        if (orders.isEmpty()) {
            System.out.println("Chưa có hóa đơn nào trong hệ thống.");
            return;
        }
        System.out.println("\n--- LỊCH SỬ GIAO DỊCH ---");
        for (Order o : orders) {
            System.out.println("Mã HĐ: " + o.getOrderId() + " | Ngày: " + o.getOrderDate() + " | Tổng thu: " + o.calculateTotal());
        }
    }
}