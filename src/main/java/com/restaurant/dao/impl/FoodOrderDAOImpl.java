package com.restaurant.dao.impl;

import com.restaurant.dao.FoodOrderDAO;
import com.restaurant.model.entity.Employee;
import com.restaurant.model.entity.FoodOrder;
import com.restaurant.model.enumtype.OrderStatus;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Đơn hàng món ăn sử dụng JPA.
 */
public class FoodOrderDAOImpl implements FoodOrderDAO {

    /**
     * Lưu hoặc cập nhật một đơn hàng.
     * Xử lý gán lại các thực thể detached (Cashier, Table) để tránh lỗi JPA.
     */
    @Override
    public void save(FoodOrder order) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            // Đảm bảo cashier không phải detached entity (thực thể bị tách rời)
            if (order.getCashier() != null) {
                String code = order.getCashier().getEmployeeCode().trim();
                Employee cashier = em.find(Employee.class, code);
                if (cashier != null) {
                    order.setCashier(cashier);
                }
            }
            
            // Đảm bảo table không phải detached entity
            if (order.getTable() != null) {
                Long tId = order.getTable().getId();
                com.restaurant.model.entity.DiningTable table = em.find(com.restaurant.model.entity.DiningTable.class, tId);
                if (table != null) {
                    order.setTable(table);
                }
            }
            
            // Nếu chưa có ID thì persist (tạo mới), nếu có rồi thì merge (cập nhật)
            if (order.getId() == null) {
                em.persist(order);
            } else {
                em.merge(order);
            }
            em.flush(); // Cố định dữ liệu xuống DB trước khi commit
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) trans.rollback();
            throw new RuntimeException("Lỗi lưu hóa đơn: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Lấy danh sách tất cả hóa đơn, bao gồm thông tin khách hàng và bàn.
     */
    @Override
    public List<FoodOrder> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT o FROM FoodOrder o LEFT JOIN FETCH o.customer LEFT JOIN FETCH o.table", FoodOrder.class).getResultList();
        } finally {
            em.close();
        }
    }

    /** Tìm hóa đơn theo ID */
    @Override
    public FoodOrder findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(FoodOrder.class, id);
        } finally {
            em.close();
        }
    }

    /** Cập nhật trạng thái của một hóa đơn cụ thể */
    @Override
    public void updateStatus(Long orderId, OrderStatus status) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            FoodOrder order = em.find(FoodOrder.class, orderId);
            if (order != null) {
                order.setStatus(status);
                em.merge(order);
            }
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) trans.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * Lấy tổng doanh thu của một nhân viên trong một ngày cụ thể (chỉ tính đơn đã thanh toán).
     */
    @Override
    public Double getTotalSalesByEmployee(String employeeCode, LocalDate date) {
        String trimmedCode = employeeCode != null ? employeeCode.trim() : "";
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            Double total = em.createQuery("SELECT SUM(o.totalAmount) FROM FoodOrder o JOIN o.cashier c WHERE c.employeeCode = :code AND o.orderDate = :date AND o.status = com.restaurant.model.enumtype.OrderStatus.PAID", Double.class)
                    .setParameter("code", trimmedCode)
                    .setParameter("date", date)
                    .getSingleResult();
            return total != null ? total : 0.0;
        }
    }

    /**
     * Đếm tổng số hóa đơn đã thanh toán của một nhân viên trong ngày.
     */
    @Override
    public Long countOrdersByEmployee(String employeeCode, LocalDate date) {
        String trimmedCode = employeeCode != null ? employeeCode.trim() : "";
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            Long count = em.createQuery("SELECT COUNT(o) FROM FoodOrder o JOIN o.cashier c WHERE c.employeeCode = :code AND o.orderDate = :date AND o.status = com.restaurant.model.enumtype.OrderStatus.PAID", Long.class)
                    .setParameter("code", trimmedCode)
                    .setParameter("date", date)
                    .getSingleResult();
            return count != null ? count : 0L;
        }
    }

    /**
     * Lấy tổng doanh thu toàn hệ thống trong ngày (tính từ ngày được cung cấp).
     */
    @Override
    public Double getTotalSales(LocalDate date) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            Double total = em.createQuery("SELECT SUM(o.totalAmount) FROM FoodOrder o WHERE o.orderDate >= :date AND o.status = com.restaurant.model.enumtype.OrderStatus.PAID", Double.class)
                    .setParameter("date", date)
                    .getSingleResult();
            return total != null ? total : 0.0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    /**
     * Đếm tổng số hóa đơn toàn hệ thống trong một ngày.
     */
    @Override
    public Long countOrders(LocalDate date) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            Long count = em.createQuery("SELECT COUNT(o) FROM FoodOrder o WHERE o.orderDate >= :date AND o.status = com.restaurant.model.enumtype.OrderStatus.PAID", Long.class)
                    .setParameter("date", date)
                    .getSingleResult();
            return count != null ? count : 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}