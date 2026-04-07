package com.restaurant.dao.impl;

import com.restaurant.dao.EmployeeDAO;
import com.restaurant.model.entity.Employee;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Nhân viên sử dụng JPA.
 */
public class EmployeeDAOImpl implements EmployeeDAO {

    /**
     * Thêm mới một nhân viên vào hệ thống.
     */
    @Override
    public void addEmployee(Employee employee) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Cập nhật thông tin nhân viên đã tồn tại.
     */
    @Override
    public void updateEmployee(Employee employee) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * "Xóa" nhân viên bằng cách chuyển trạng thái sang "Nghỉ việc".
     * Không xóa hẳn bản ghi để giữ lịch sử hóa đơn/log.
     */
    @Override
    public void deleteEmployee(String employeeCode) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Employee employee = em.find(Employee.class, employeeCode);
            if (employee != null) {
                employee.setStatus("Nghỉ việc");
                em.merge(employee);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Tìm nhân viên theo mã nhân viên.
     */
    @Override
    public Employee getEmployeeByCode(String employeeCode) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.find(Employee.class, employeeCode);
        }
    }

    /**
     * Lấy danh sách tất cả nhân viên.
     */
    @Override
    public List<Employee> getAllEmployees() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        }
    }

    /**
     * Thực hiện kiểm tra đăng nhập dựa trên mã nhân viên, mật khẩu và vai trò.
     */
    @Override
    public Employee login(String employeeCode, String password, String role) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            List<Employee> results = em.createQuery(
                    "SELECT e FROM Employee e WHERE e.employeeCode = :code AND e.password = :password",
                    Employee.class)
                    .setParameter("code", employeeCode)
                    .setParameter("password", password)
                    .getResultList();
            
            Employee employee = results.isEmpty() ? null : results.get(0);
            
            // Kiểm tra khớp vai trò (Admin/Nhân viên)
            if (employee != null) {
                 if (role.equals("Quản trị viên") && employee.getRole().equals("Quản trị viên")) {
                     return employee;
                 }
                 if (!role.equals("Quản trị viên") && !employee.getRole().equals("Quản trị viên")) {
                     return employee;
                 }
                 return null;
            }
            return null;
        }
    }
}
