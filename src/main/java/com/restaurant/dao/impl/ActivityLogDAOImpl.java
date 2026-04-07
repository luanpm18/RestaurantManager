package com.restaurant.dao.impl;

import com.restaurant.dao.ActivityLogDAO;
import com.restaurant.model.entity.ActivityLog;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Nhật ký hoạt động bằng JPA/Hibernate.
 */
public class ActivityLogDAOImpl implements ActivityLogDAO {

    /**
     * Thêm một bản ghi nhật ký mới vào cơ sở dữ liệu.
     * Sử dụng EntityManager để quản lý transaction.
     */
    @Override
    public void addLog(ActivityLog log) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin(); // Bắt đầu transaction
            em.persist(log); // Lưu đối tượng vào DB
            tx.commit(); // Hoàn tất transaction
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback(); // Hoàn tác nếu có lỗi
            throw e;
        } finally {
            em.close(); // Đảm bảo đóng EntityManager
        }
    }

    /**
     * Lấy toàn bộ danh sách nhật ký, sắp xếp theo thời gian giảm dần.
     */
    @Override
    public List<ActivityLog> getAllLogs() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT a FROM ActivityLog a ORDER BY a.actionTime DESC", ActivityLog.class).getResultList();
        }
    }

    /**
     * Lấy danh sách nhật ký với số lượng giới hạn, sắp xếp theo thời gian mới nhất.
     */
    @Override
    public List<ActivityLog> getLogsByLimit(int limit) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT a FROM ActivityLog a ORDER BY a.actionTime DESC", ActivityLog.class)
                     .setMaxResults(limit)
                     .getResultList();
        }
    }

    /**
     * Xóa toàn bộ dữ liệu nhật ký trong bảng ActivityLog.
     */
    @Override
    public void deleteAllLogs() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            // Thực hiện câu lệnh JPQL để xóa toàn bộ
            em.createQuery("DELETE FROM ActivityLog a").executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
