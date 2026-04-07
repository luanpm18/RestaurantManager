package com.restaurant.dao.impl;
import com.restaurant.dao.OrderItemDAO;
import com.restaurant.model.entity.OrderItem;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Triển khai các thao tác dữ liệu cho Chi tiết đơn hàng (OrderItem) sử dụng JPA.
 */
public class OrderItemDAOImpl implements OrderItemDAO {
    /**
     * Tìm danh sách các món ăn thuộc một mã hóa đơn cụ thể.
     */
    @Override
    public List<OrderItem> findByOrderId(Long orderId) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT i FROM OrderItem i WHERE i.order.id = :orderId", OrderItem.class)
                    .setParameter("orderId", orderId).getResultList();
        }
    }
}