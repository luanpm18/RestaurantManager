package com.restaurant.dao;
import com.restaurant.model.entity.Customer;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Khách hàng.
 */
public interface CustomerDAO {
    /** Lưu thông tin khách hàng mới */
    void save(Customer customer);
    /** Cập nhật thông tin khách hàng */
    void update(Customer customer);
    /** Tìm khách hàng theo ID */
    Customer findById(Long id);
    /** Lấy danh sách tất cả khách hàng */
    List<Customer> findAll();
    /** Tìm khách hàng theo mã số */
    Customer findByCode(String code);
    /** Tìm khách hàng theo số điện thoại */
    Customer findByPhone(String phone);
}