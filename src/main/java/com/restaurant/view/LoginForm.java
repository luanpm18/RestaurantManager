package com.restaurant.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

import com.restaurant.controller.EmployeeController;
import com.restaurant.controller.ActivityLogController;
import com.restaurant.model.entity.Employee;

/**
 * Giao diện Đăng nhập của hệ thống Quản lý nhà hàng.
 * Hỗ trợ các vai trò: Quản trị viên và Nhân viên Thu ngân.
 */
public class LoginForm extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRole;
    private JButton btnLogin;

    public LoginForm() {
        setTitle("Hệ Thống Quản Lý Nhà Hàng - Đăng Nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null); // Hiển thị giữa màn hình
        getContentPane().setBackground(Color.WHITE);

        // Sử dụng BorderLayout cho Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        setContentPane(mainPanel);

        // --- PHẦN BÊN TRÁI: FORM ĐĂNG NHẬP ---
        JPanel pnlLeft = new JPanel(new BorderLayout(10, 10));
        pnlLeft.setBackground(Color.WHITE);
        pnlLeft.setPreferredSize(new Dimension(400, 500));
        pnlLeft.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 1. Tiêu đề
        JLabel lblHeader = new JLabel("ĐĂNG NHẬP", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setForeground(new Color(44, 62, 80));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        pnlLeft.add(lblHeader, BorderLayout.NORTH);

        // 2. Trung tâm: Form nhập liệu
        JPanel pnlCenter = new JPanel(new GridBagLayout());
        pnlCenter.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);

        // Dòng 1: Tài khoản
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblUser = new JLabel("Tài khoản:");
        lblUser.setFont(labelFont);
        pnlCenter.add(lblUser, gbc);
        
        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        txtUsername.setFont(inputFont);
        txtUsername.setPreferredSize(new Dimension(200, 35));
        pnlCenter.add(txtUsername, gbc);

        // Dòng 2: Mật khẩu
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(labelFont);
        pnlCenter.add(lblPass, gbc);
        
        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        txtPassword.setFont(inputFont);
        txtPassword.setPreferredSize(new Dimension(200, 35));
        pnlCenter.add(txtPassword, gbc);

        // Dòng 3: Vai trò
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblRole = new JLabel("Vai trò:");
        lblRole.setFont(labelFont);
        pnlCenter.add(lblRole, gbc);
        
        gbc.gridx = 1;
        cbRole = new JComboBox<>(new String[]{"Nhân viên Thu ngân", "Quản trị viên"});
        cbRole.setFont(inputFont);
        cbRole.setPreferredSize(new Dimension(200, 35));
        cbRole.setBackground(Color.WHITE);
        pnlCenter.add(cbRole, gbc);

        pnlLeft.add(pnlCenter, BorderLayout.CENTER);

        // 3. Nút bấm
        JPanel pnlSouth = new JPanel();
        pnlSouth.setBackground(Color.WHITE);
        btnLogin = new JButton("Đăng Nhập");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setPreferredSize(new Dimension(150, 40));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pnlSouth.add(btnLogin);
        pnlSouth.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        pnlLeft.add(pnlSouth, BorderLayout.SOUTH);

        mainPanel.add(pnlLeft, BorderLayout.WEST);

        // --- PHẦN BÊN PHẢI: HÌNH ẢNH ---
        try {
            // Load ảnh từ tài nguyên
            java.net.URL imgURL = getClass().getResource("/images/login_bg.png");
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                // Scale ảnh để vừa vặn
                Image img = icon.getImage().getScaledInstance(450, 500, Image.SCALE_SMOOTH);
                JLabel lblImage = new JLabel(new ImageIcon(img));
                mainPanel.add(lblImage, BorderLayout.CENTER);
            } else {
                // Fallback nếu không tìm thấy ảnh
                JPanel pnlFallback = new JPanel();
                pnlFallback.setBackground(new Color(236, 240, 241));
                mainPanel.add(pnlFallback, BorderLayout.CENTER);
                System.err.println("Không tìm thấy login_bg.png");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Xử lý sự kiện đăng nhập
        btnLogin.addActionListener(this::handleLogin);
    }

    /**
     * Xử lý logic đăng ký và kiểm tra thông tin đăng nhập.
     */
    private void handleLogin(ActionEvent e) {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String role = (String) cbRole.getSelectedItem();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        EmployeeController empController = new EmployeeController();
        ActivityLogController logController = new ActivityLogController();

        // Tài khoản mặc định cho lần đầu đăng nhập (cố định trong code để khôi phục)
        if ("Quản trị viên".equals(role) && user.equals("admin") && pass.equals("123")) {
            logController.logAction("admin", "Đăng nhập", "Đăng nhập bằng tài khoản mặc định");
            JOptionPane.showMessageDialog(this, "Chào mừng Admin!");
            new AdminDashboard().setVisible(true);
            this.dispose();
            return;
        }

        // Kiểm tra thông tin đăng nhập từ cơ sở dữ liệu
        Employee emp = empController.login(user, pass, role);
        if (emp != null) {
            // Kiểm tra trạng thái nhân viên (có đang làm việc hay đã nghỉ)
            if ("Nghỉ việc".equals(emp.getStatus())) {
                JOptionPane.showMessageDialog(this, "Tài khoản hệ thống đã bị vô hiệu hoá!");
                return;
            }
            logController.logAction(user, "Đăng nhập", "Đăng nhập thành công với vai trò: " + role);

            // Cập nhật Last Login
            emp.setLastLogin(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy")));
            empController.updateEmployee(emp);

            if ("Quản trị viên".equals(role) || "Quản trị viên".equals(emp.getRole())) {
                JOptionPane.showMessageDialog(this, "Chào mừng Quản trị viên: " + emp.getFullName());
                new AdminDashboard().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Ca làm việc của: " + emp.getFullName());
                new EmployeeDashboard(emp).setVisible(true);
            }
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Sai tài khoản, mật khẩu hoặc vai trò!");
        }
    }

    public static void main(String[] args) {
        // Cài đặt giao diện giống hệ điều hành (Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}