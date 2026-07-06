package com.productmanagement.repository;

import java.util.List;
import java.util.Map; // Nhớ có thư viện này

public interface IRepository<T> {
    void add(String id, T item);
    void update(String id, T item);
    void delete(String id);
    T findById(String id);
    List<T> findAll();

    //hàm này để các tầng khác được phép gọi
    Map<String, T> getDataStore();
    void setDataStore(Map<String, T> dataStore);
}

/**
 * Generic Type Pramater(Tham số kiểu dữ liệu tổng quát) <T>
 * có nghĩa interface này chưa biết sẽ quản lý kiểu lệu gì. Khi sử dụng
 * thì người dùng sẽ tự chỉ định
 */











/**
 * Interface này là một bản quy chuẩn định nghĩa 5 thao tác CRUD(thêm, sửa, xóa, tìm, lấy tất cả)
 *
 * <T> : Type Paramater
 *
 * interface IRepository<T>: là một interface để chứa 'đồ' kiểu T (T là gì thì người mua tự định nghĩa)
 */

/**
 *
 *void add(String id, T item);: Thêm một món đồ (kiểu T) vào kho với mã là id.
 *
 * void update(String id, T item);: Cập nhật thông tin món đồ kiểu T với là id.
 *
 * void delete(String id);: Xóa món đồ khỏi kho dựa vào mã id.
 *
 * T findById(String id);: Đi tìm và lấy ra món đồ (trả về đúng kiểu T) dựa vào mã id.
 *
 * List<T> findAll();: Bê nguyên toàn bộ các món đồ đang có trong kho ra (trả về một danh sách các món kiểu T).
 */