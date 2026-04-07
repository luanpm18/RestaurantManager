package com.restaurant.dao.impl;
import com.restaurant.dao.CustomerDAO;
import com.restaurant.model.entity.Customer;
import com.restaurant.util.JPAUtil;
import jakarta.persistence.EntityManager;

/**
 * Triển khai các thao tác dữ liệu cho Khách hàng sử dụng JPA.
 */
public class CustomerDAOImpl implements CustomerDAO {
    /** Lưu khách hàng mới vào cơ sở dữ liệu */
    @Override
    public void save(Customer customer) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();
        }
    }
    /** Cập nhật thông tin khách hàng hiện tại */
    @Override
    public void update(Customer customer) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            em.merge(customer);
            em.getTransaction().commit();
        }
    }
    /** Tìm khách hàng theo khóa chính (ID) */
    @Override
    public Customer findById(Long id) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.find(Customer.class, id);
        }
    }
    /** Lấy danh sách tất cả khách hàng đang hoạt động */
    @Override
    public java.util.List<Customer> findAll() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT c FROM Customer c WHERE c.active = true", Customer.class).getResultList();
        }
    }
    /** Tìm khách hàng theo mã khách hàng */
    @Override
    public Customer findByCode(String code) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT c FROM Customer c WHERE c.customerCode = :code AND c.active = true", Customer.class)
                    .setParameter("code", code).getSingleResult();
        } catch (Exception e) { return null; }
    }
    /** Tìm khách hàng theo số điện thoại */
    @Override
    public Customer findByPhone(String phone) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("SELECT c FROM Customer c WHERE c.phone = :phone AND c.active = true", Customer.class)
                    .setParameter("phone", phone).getSingleResult();
        } catch (Exception e) { return null; }
    }
}