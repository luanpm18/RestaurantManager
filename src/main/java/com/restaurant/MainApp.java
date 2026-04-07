package com.restaurant;

import com.restaurant.util.JPAUtil;
import com.restaurant.view.LoginForm;
import javax.swing.*;

/**
 * Lớp khởi chạy chính của ứng dụng Quản lý nhà hàng (Main Entry Point).
 */
public class MainApp {
    /**
     * Phương thức khởi chạy ứng dụng.
     * Cấu hình giao diện, kiểm tra kết nối Database và mở trang đăng nhập.
     */
    public static void main(String[] args) {
        // 1. Thiết lập Look and Feel để giao diện Swing trông hiện đại hơn (giống
        // Windows/MacOS)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // 2. Kiểm tra kết nối Database khi khởi động ứng dụng
        // Việc gọi getEntityManagerFactory() ở đây giúp ứng dụng "warm-up" Hibernate
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("Đang kết nối đến cơ sở dữ liệu...");
                JPAUtil.getEntityManagerFactory();
                System.out.println("Kết nối Database thành công!");

                // 3. Mở Form đăng nhập
                LoginForm loginForm = new LoginForm();
                loginForm.setVisible(true);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Không thể kết nối đến cơ sở dữ liệu!\nVui lòng kiểm tra lại MySQL và file persistence.xml",
                        "Lỗi hệ thống",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                System.exit(0);
            }
        });

        // 4. Đảm bảo đóng kết nối an toàn khi tắt ứng dụng
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Đang đóng kết nối Database...");
            JPAUtil.shutdown();
        }));
    }
}