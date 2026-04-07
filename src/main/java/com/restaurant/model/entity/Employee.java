package com.restaurant.model.entity;

import jakarta.persistence.*;

/**
 * Thực thể đại diện cho Nhân viên trong hệ thống.
 */
@Entity
@Table(name = "Employee")
public class Employee {

    @Id
    @Column(name = "employee_code", nullable = false, unique = true, length = 20)
    private String employeeCode; // Mã nhân viên (khóa chính)

    @Column(name = "full_name", nullable = false)
    private String fullName; // Họ và tên đầy đủ

    @Column(name = "password", nullable = false)
    private String password; // Mật khẩu đăng nhập

    @Column(name = "role", nullable = false)
    private String role; // Vai trò: Quản trị viên, Thu ngân, Phục vụ, Quản lý

    @Column(name = "status", nullable = false)
    private String status; // Trạng thái: Hoạt động, Nghỉ việc

    @Column(name = "last_login")
    private String lastLogin; // Thời gian đăng nhập cuối cùng

    public Employee() {
    }

    public Employee(String employeeCode, String fullName, String password, String role, String status) {
        this.employeeCode = employeeCode;
        this.fullName = fullName;
        this.password = password;
        this.role = role;
        this.status = status;
        this.lastLogin = "Chưa đăng nhập";
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }
}
