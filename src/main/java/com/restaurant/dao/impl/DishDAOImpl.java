package com.restaurant.dao.impl;
import com.restaurant.dao.DishDAO;
import com.restaurant.model.entity.Dish;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Món ăn sử dụng JPA.
 */
public class DishDAOImpl implements DishDAO {
    /** Lưu món ăn mới */
    @Override
    public void save(Dish dish) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            em.persist(dish);
            em.getTransaction().commit();
        }
    }
    /** Lấy toàn bộ thực đơn trong hệ thống */
    @Override
    public List<Dish> findAll() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("FROM Dish", Dish.class).getResultList();
        }
    }
    /** Lấy danh sách các món ăn đang sẵn sàng phục vụ */
    @Override
    public List<Dish> findAvailableDishes() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("FROM Dish d WHERE d.available = true", Dish.class).getResultList();
        }
    }
    /** Tìm món ăn theo ID */
    @Override
    public Dish findById(Long id) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.find(Dish.class, id);
        }
    }
    /** Cập nhật thông tin món ăn */
    @Override
    public void update(Dish dish) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            em.merge(dish);
            em.getTransaction().commit();
        }
    }
}