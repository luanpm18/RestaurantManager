package com.restaurant.controller;

import com.restaurant.dao.EmployeeDAO;
import com.restaurant.dao.impl.EmployeeDAOImpl;
import com.restaurant.model.entity.Employee;

import java.util.List;

/**
 * Controller quản lý thông tin nhân viên.
 * Cung cấp các chức năng thêm, sửa, xóa, lấy thông tin và đăng nhập cho nhân viên.
 */
public class EmployeeController {
    private final EmployeeDAO employeeDAO = new EmployeeDAOImpl();

    /**
     * Thêm mới một nhân viên vào hệ thống.
     * 
     * @param employee Đối tượng Employee chứa thông tin nhân viên cần thêm.
     * @return true nếu thêm thành công, false nếu thất bại.
     */
    public boolean addEmployee(Employee employee) {
        try {
            employeeDAO.addEmployee(employee);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Cập nhật thông tin của một nhân viên đã tồn tại.
     * 
     * @param employee Đối tượng Employee chứa thông tin cập nhật.
     * @return true nếu cập nhật thành công, false nếu thất bại.
     */
    public boolean updateEmployee(Employee employee) {
        try {
            employeeDAO.updateEmployee(employee);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xóa một nhân viên khỏi hệ thống dựa trên mã nhân viên.
     * 
     * @param employeeCode Mã định danh của nhân viên cần xóa.
     * @return true nếu xóa thành công, false nếu thất bại.
     */
    public boolean deleteEmployee(String employeeCode) {
        try {
            employeeDAO.deleteEmployee(employeeCode);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Lấy thông tin chi tiết của một nhân viên dựa trên mã nhân viên.
     * 
     * @param employeeCode Mã định danh của nhân viên.
     * @return Đối tượng Employee tương ứng, hoặc null nếu không tìm thấy.
     */
    public Employee getEmployee(String employeeCode) {
        return employeeDAO.getEmployeeByCode(employeeCode);
    }

    /**
     * Lấy danh sách tất cả nhân viên có trong hệ thống.
     * 
     * @return Danh sách các đối tượng Employee.
     */
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    /**
     * Thực hiện chức năng đăng nhập cho nhân viên.
     * 
     * @param username Tên đăng nhập.
     * @param password Mật khẩu.
     * @param role Vai trò của nhân viên (ví dụ: Admin, Employee).
     * @return Đối tượng Employee nếu đăng nhập thành công, null nếu sai thông tin.
     */
    public Employee login(String username, String password, String role) {
        return employeeDAO.login(username, password, role);
    }
}
