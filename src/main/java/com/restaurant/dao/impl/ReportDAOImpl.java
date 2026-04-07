package com.restaurant.dao.impl;

import com.restaurant.dao.ReportDAO;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho báo cáo và thống kê (Report) sử dụng JPA.
 */
public class ReportDAOImpl implements ReportDAO {

    /** Tính tổng doanh thu từ tất cả các đơn hàng (loại trừ đơn đã hủy) */
    @Override
    public Double getTotalRevenue() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT SUM(o.totalAmount) FROM FoodOrder o WHERE o.status != :cancelled";
            Double result = em.createQuery(jpql, Double.class)
                              .setParameter("cancelled", com.restaurant.model.enumtype.OrderStatus.CANCELLED)
                              .getSingleResult();
            return result != null ? result : 0.0;
        }
    }

    /** Đếm tổng số lượng đơn hàng có trong hệ thống */
    @Override
    public Long getTotalOrders() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT COUNT(o) FROM FoodOrder o", Long.class).getSingleResult();
        }
    }

    /** Lấy danh sách các món ăn có số lượng bán ra cao nhất */
    @Override
    public List<Object[]> getTopSellingDishes(int limit) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT i.dish.dishName, SUM(i.quantity) as totalQty " +
                    "FROM OrderItem i " +
                    "GROUP BY i.dish.dishName " +
                    "ORDER BY totalQty DESC";
            return em.createQuery(jpql, Object[].class).setMaxResults(limit).getResultList();
        }
    }

    /** Tìm các món ăn có trong thực đơn nhưng chưa từng được khách đặt */
    @Override
    public List<Object[]> getDishesNeverOrdered() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            // Dùng SELECT d.dishName, (0) để tạo thành Object[]
            String jpql = "SELECT d.dishName, 0L FROM Dish d WHERE d NOT IN (SELECT i.dish FROM OrderItem i)";
            return em.createQuery(jpql, Object[].class).getResultList();
        }
    }

    /** Thống kê doanh thu theo từng tháng trong một năm cụ thể */
    @Override
    public List<Object[]> getRevenueByMonth(int year) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT MONTH(o.orderDate), SUM(o.totalAmount) " +
                    "FROM FoodOrder o " +
                    "WHERE YEAR(o.orderDate) = :year " +
                    "GROUP BY MONTH(o.orderDate) " +
                    "ORDER BY MONTH(o.orderDate) ASC";
            return em.createQuery(jpql, Object[].class).setParameter("year", year).getResultList();
        }
    }

    /** Thống kê doanh thu theo từng ngày trong một tháng của năm nhất định */
    @Override
    public List<Object[]> getRevenueByDay(int month, int year) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT DAY(o.orderDate), SUM(o.totalAmount) " +
                    "FROM FoodOrder o " +
                    "WHERE YEAR(o.orderDate) = :year AND MONTH(o.orderDate) = :month " +
                    "GROUP BY DAY(o.orderDate) " +
                    "ORDER BY DAY(o.orderDate) ASC";
            return em.createQuery(jpql, Object[].class)
                    .setParameter("year", year)
                    .setParameter("month", month)
                    .getResultList();
        }
    }

    /** Lấy danh sách khách hàng có tổng chi tiêu cao nhất */
    @Override
    public List<Object[]> getTopSpendingCustomers(int limit) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT o.customer.fullName, SUM(o.totalAmount) " +
                    "FROM FoodOrder o " +
                    "GROUP BY o.customer.fullName " +
                    "ORDER BY SUM(o.totalAmount) DESC";
            return em.createQuery(jpql, Object[].class).setMaxResults(limit).getResultList();
        }
    }

    /** Thống kê số lượng đơn hàng phân loại theo trạng thái (PAID, UNPAID, CANCELLED) */
    @Override
    public List<Object[]> getOrderCountByStatus() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT o.status, COUNT(o) FROM FoodOrder o GROUP BY o.status";
            return em.createQuery(jpql, Object[].class).getResultList();
        }
    }

    /** Tính giá trị doanh thu trung bình trên mỗi đơn hàng (loại trừ đơn đã hủy) */
    @Override
    public Double getAverageOrderValue() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            String jpql = "SELECT AVG(o.totalAmount) FROM FoodOrder o WHERE o.status != :cancelled";
            Double result = em.createQuery(jpql, Double.class)
                              .setParameter("cancelled", com.restaurant.model.enumtype.OrderStatus.CANCELLED)
                              .getSingleResult();
            return result != null ? result : 0.0;
        }
    }
}