package com.restaurant.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Lớp tiện ích quản lý kết nối cơ sở dữ liệu qua JPA (Java Persistence API).
 */
public class JPAUtil {
    // Tên của Persistence Unit phải trùng với tên trong file persistence.xml
    private static final String PERSISTENCE_UNIT_NAME = "restaurantPU";

    private static EntityManagerFactory factory;

    /**
     * Khởi tạo và trả về EntityManagerFactory.
     * Sử dụng mô hình Singleton để đảm bảo chỉ có 1 Factory duy nhất trong suốt vòng đời ứng dụng.
     */
    public static EntityManagerFactory getEntityManagerFactory() {
        if (factory == null) {
            try {
                factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            } catch (Exception e) {
                System.err.println("Lỗi khởi tạo EntityManagerFactory: " + e.getMessage());
                e.printStackTrace();
                throw new RuntimeException("Không thể kết nối đến cơ sở dữ liệu!");
            }
        }
        return factory;
    }

    /**
     * Đóng Factory khi ứng dụng kết thúc để giải phóng tài nguyên hệ thống.
     */
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}