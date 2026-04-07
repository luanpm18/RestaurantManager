package com.restaurant.dao.impl;

import com.restaurant.dao.TableDAO;
import com.restaurant.model.entity.DiningTable;
import com.restaurant.model.enumtype.TableStatus;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Bàn ăn (DiningTable) sử dụng JPA.
 */
public class TableDAOImpl implements TableDAO {
    /** Lưu thông tin bàn ăn mới */
    @Override
    public void save(DiningTable table) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(table);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /** Cập nhật thông tin bàn ăn hiện có */
    @Override
    public void update(DiningTable table) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(table);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /** Xóa một bàn ăn khỏi hệ thống */
    @Override
    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            DiningTable table = em.find(DiningTable.class, id);
            if (table != null) em.remove(table);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /** Tìm bàn ăn theo ID */
    @Override
    public DiningTable findById(Long id) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.find(DiningTable.class, id);
        }
    }

    /** Tìm bàn ăn theo số hiệu bàn */
    @Override
    public DiningTable findByTableNo(String tableNo) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            List<DiningTable> results = em.createQuery("SELECT t FROM DiningTable t WHERE t.tableNo = :no", DiningTable.class)
                    .setParameter("no", tableNo)
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        }
    }

    /** Lấy danh sách tất cả các bàn ăn */
    @Override
    public List<DiningTable> findAll() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT t FROM DiningTable t", DiningTable.class).getResultList();
        }
    }

    /** Lấy danh sách bàn ăn theo trạng thái (AVAILABLE, OCCUPIED, RESERVED) */
    @Override
    public List<DiningTable> findByStatus(TableStatus status) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT t FROM DiningTable t WHERE t.status = :status", DiningTable.class)
                    .setParameter("status", status)
                    .getResultList();
        }
    }
}
