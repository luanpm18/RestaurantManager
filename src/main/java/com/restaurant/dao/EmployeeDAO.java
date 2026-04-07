package com.restaurant.dao;

import com.restaurant.model.entity.Employee;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Nhân viên.
 */
public interface EmployeeDAO {
    /** Thêm nhân viên mới */
    void addEmployee(Employee employee);
    /** Cập nhật thông tin nhân viên */
    void updateEmployee(Employee employee);
    /** Xóa nhân viên theo mã nhân viên */
    void deleteEmployee(String employeeCode);
    /** Tìm nhân viên theo mã */
    Employee getEmployeeByCode(String employeeCode);
    /** Lấy toàn bộ danh sách nhân viên */
    List<Employee> getAllEmployees();
    /** Kiểm tra đăng nhập */
    Employee login(String employeeCode, String password, String role);
}
