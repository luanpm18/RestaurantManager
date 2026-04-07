package com.restaurant.service;
import com.restaurant.model.entity.Customer;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ liên quan đến Khách hàng.
 */
public interface CustomerService {
    /** Đăng ký khách hàng mới vào hệ thống */
    void registerCustomer(Customer customer);
    /** Tìm khách hàng theo mã khách hàng */
    Customer getCustomerByCode(String code);
    /** Lấy danh sách toàn bộ khách hàng đang hoạt động */
    List<Customer> getAllCustomers();
    /** Lấy thông tin khách hàng theo số điện thoại (chỉ tra cứu, không tạo mới) */
    Customer getCustomerByPhone(String phone);
    
    /** Lấy thông tin khách hàng theo số điện thoại, nếu chưa có thì tạo mới */
    Customer getOrCreateCustomer(String phone, String name);
    /** Cập nhật điểm tích lũy và hạng thành viên sau mỗi hóa đơn */
    void updatePointsAndRank(Long customerId, Double orderAmount);
    /** Quét toàn bộ danh sách khách hàng để cập nhật lại hạng thành viên */
    void recalculateAllRanks();
    /** Vô hiệu hóa (xóa mềm) khách hàng theo mã */
    void deactivateCustomer(String code);
}