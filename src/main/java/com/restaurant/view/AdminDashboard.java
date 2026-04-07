package com.restaurant.view;

import com.restaurant.controller.*;
import com.restaurant.model.dto.DishDTO;
import com.restaurant.model.entity.ActivityLog;
import com.restaurant.model.entity.Employee;
import com.restaurant.util.UIHelper;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Giao diện Quản trị viên (Admin Dashboard).
 * Cho phép quản lý thực đơn, nhân viên, sơ đồ bàn và xem báo cáo doanh thu.
 */
public class AdminDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private ReportController reportController;
    private DishController dishController;
    private ActivityLogController logController;
    private EmployeeController employeeController;
    private CustomerController customerController;
    private TableController tableController;

    public AdminDashboard() {
        reportController = new ReportController();
        dishController = new DishController();
        logController = new ActivityLogController();
        employeeController = new EmployeeController();
        customerController = new CustomerController();
        tableController = new TableController();

        setTitle("Hệ Thống Quản Lý Nhà Hàng - ADMIN");
        setSize(1100, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIHelper.BG_COLOR);
        setContentPane(mainPanel);

        // Header
        mainPanel.add(createHeader(), BorderLayout.NORTH);

        // Tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIHelper.FONT_BOLD);
        tabbedPane.setBackground(Color.WHITE);
        
        tabbedPane.addTab("  Thống kê  ", createReportTab());
        tabbedPane.addTab("  Danh mục & Giá  ", createMenuTab());
        tabbedPane.addTab("  Nhân viên  ", createEmployeeTab());
        tabbedPane.addTab("  Sơ đồ bàn  ", createTableTab());
        tabbedPane.addTab("  Hệ thống  ", createSystemTab());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(UIHelper.PRIMARY_COLOR);
        pnlHeader.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel lblTitle = new JLabel("QUẢN TRỊ HỆ THỐNG");
        lblTitle.setFont(UIHelper.FONT_HEADER);
        lblTitle.setForeground(Color.WHITE);
        pnlHeader.add(lblTitle, BorderLayout.WEST);

        JButton btnLogout = UIHelper.createStyledButton("Đăng Xuất", UIHelper.DANGER_COLOR, Color.WHITE);
        btnLogout.addActionListener(e -> {
            logController.logAction("admin", "Đăng xuất", "Đăng xuất từ Admin");
            new LoginForm().setVisible(true);
            this.dispose();
        });
        pnlHeader.add(btnLogout, BorderLayout.EAST);

        return pnlHeader;
    }

    private JPanel createReportTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        // Summary Cards
        JPanel pnlSummary = new JPanel(new GridLayout(1, 3, 20, 0));
        pnlSummary.setBackground(UIHelper.BG_COLOR);
        
        Double totalRev = reportController.fetchTotalRevenue();
        pnlSummary.add(UIHelper.createCard("TỔNG DOANH THU", totalRev != null ? String.format("%,.0f VNĐ", totalRev) : "0 VNĐ", UIHelper.SUCCESS_COLOR));
        
        Long totalOrders = reportController.fetchTotalOrders();
        pnlSummary.add(UIHelper.createCard("TỔNG HÓA ĐƠN", totalOrders != null ? String.valueOf(totalOrders) : "0", UIHelper.SECONDARY_COLOR));
        
        int totalCustomers = 0;
        try { totalCustomers = customerController.getAll().size(); } catch (Exception e) {}
        pnlSummary.add(UIHelper.createCard("KHÁCH HÀNG", totalCustomers + " Thành viên", new Color(155, 89, 182)));

        panel.add(pnlSummary, BorderLayout.NORTH);

        // Chart area
        JPanel pnlChart = new JPanel(new BorderLayout(10, 10));
        pnlChart.setBackground(Color.WHITE);
        pnlChart.setBorder(UIHelper.CARD_BORDER);

        JPanel pnlControls = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlControls.setBackground(Color.WHITE);
        
        JRadioButton rdoByYear = new JRadioButton("Theo Năm", true);
        JRadioButton rdoByMonth = new JRadioButton("Theo Tháng");
        rdoByYear.setBackground(Color.WHITE); rdoByMonth.setBackground(Color.WHITE);
        ButtonGroup bg = new ButtonGroup(); bg.add(rdoByYear); bg.add(rdoByMonth);

        JComboBox<String> cbMonth = new JComboBox<>(new String[] {
                "Tháng 1", "Tháng 2", "Tháng 3", "Tháng 4", "Tháng 5", "Tháng 6",
                "Tháng 7", "Tháng 8", "Tháng 9", "Tháng 10", "Tháng 11", "Tháng 12"
        });
        cbMonth.setEnabled(false);
        JTextField txtYear = new JTextField(String.valueOf(java.time.LocalDate.now().getYear()), 5);
        JButton btnView = UIHelper.createStyledButton("Xem Biểu Đồ", UIHelper.SECONDARY_COLOR, Color.WHITE);

        rdoByYear.addActionListener(e -> cbMonth.setEnabled(false));
        rdoByMonth.addActionListener(e -> cbMonth.setEnabled(true));

        pnlControls.add(rdoByYear); pnlControls.add(rdoByMonth);
        pnlControls.add(new JLabel("Tháng:")); pnlControls.add(cbMonth);
        pnlControls.add(new JLabel("Năm:")); pnlControls.add(txtYear);
        pnlControls.add(btnView);
        
        pnlChart.add(pnlControls, BorderLayout.NORTH);

        ChartPanel chartPanel = new ChartPanel(null);
        chartPanel.setBackground(Color.WHITE);
        pnlChart.add(chartPanel, BorderLayout.CENTER);

        btnView.addActionListener(e -> {
            try {
                int year = Integer.parseInt(txtYear.getText().trim());
                boolean isMonth = rdoByMonth.isSelected();
                DefaultCategoryDataset dataset = new DefaultCategoryDataset();
                JFreeChart chart;

                if (isMonth) {
                    int month = cbMonth.getSelectedIndex() + 1;
                    int days = java.time.YearMonth.of(year, month).lengthOfMonth();
                    for (int i = 1; i <= days; i++) dataset.addValue(0, "Doanh Thu", String.valueOf(i));
                    List<Object[]> daily = reportController.fetchDailyRevenue(month, year);
                    if (daily != null) for (Object[] r : daily) dataset.addValue((Double)r[1], "Doanh Thu", String.valueOf(r[0]));
                    chart = ChartFactory.createLineChart("Doanh Thu " + month + "/" + year, "Ngày", "VNĐ", dataset, PlotOrientation.VERTICAL, false, true, false);
                } else {
                    for (int i = 1; i <= 12; i++) dataset.addValue(0, "Doanh Thu", "T" + i);
                    List<Object[]> monthly = reportController.fetchMonthlyRevenue(year);
                    if (monthly != null) for (Object[] r : monthly) dataset.addValue((Double)r[1], "Doanh Thu", "T" + r[0]);
                    chart = ChartFactory.createBarChart("Doanh Thu Năm " + year, "Tháng", "VNĐ", dataset, PlotOrientation.VERTICAL, false, true, false);
                }
                chart.setBackgroundPaint(Color.WHITE);
                chartPanel.setChart(chart);
            } catch (Exception ex) { JOptionPane.showMessageDialog(panel, "Lỗi: " + ex.getMessage()); }
        });

        panel.add(pnlChart, BorderLayout.CENTER);
        btnView.doClick();

        return panel;
    }

    /** Tạo Tab Quản lý thực đơn (Món ăn và Giá cả) */
    private JPanel createMenuTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        JPanel pnlTable = new JPanel(new BorderLayout(0, 10));
        pnlTable.setBackground(Color.WHITE);
        pnlTable.setBorder(UIHelper.CARD_BORDER);

        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlActions.setBackground(Color.WHITE);
        JButton btnAdd = UIHelper.createStyledButton("Thêm mặt hàng", UIHelper.SUCCESS_COLOR, Color.WHITE);
        JButton btnPrice = UIHelper.createStyledButton("Sửa món", UIHelper.SECONDARY_COLOR, Color.WHITE);
        JButton btnDel = UIHelper.createStyledButton("Xóa món", UIHelper.DANGER_COLOR, Color.WHITE);
        pnlActions.add(btnAdd); pnlActions.add(btnPrice); pnlActions.add(btnDel);
        pnlTable.add(pnlActions, BorderLayout.NORTH);

        String[] cols = { "ID", "Mã Món", "Tên Món Ăn", "Danh Mục", "Đơn Giá (VNĐ)", "Tình Trạng" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        UIHelper.setupTable(table);
        pnlTable.add(new JScrollPane(table), BorderLayout.CENTER);

        Runnable refresh = () -> {
            model.setRowCount(0);
            List<DishDTO> dishes = dishController.getAvailableMenu();
            for (DishDTO d : dishes) model.addRow(new Object[] { d.getId(), d.getDishCode(), d.getDishName(), d.getCategory(), String.format("%,.0f", d.getUnitPrice()), "Còn hàng" });
        };
        refresh.run();

        // Button logic (minimized for readability, same as original)
        btnAdd.addActionListener(e -> {
            JTextField tC = new JTextField(); JTextField tN = new JTextField(); JTextField tP = new JTextField();
            JComboBox<String> cb = new JComboBox<>(new String[] { "Món khai vị", "Món chính", "Món tráng miệng", "Đồ uống", "Món thêm" });
            Object[] msg = { "Mã:", tC, "Tên:", tN, "Giá:", tP, "Loại:", cb };
            if (JOptionPane.showConfirmDialog(panel, msg, "Thêm Món", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    dishController.createDish(new DishDTO(null, tC.getText(), tN.getText(), Double.parseDouble(tP.getText().replace(",", "")), (String)cb.getSelectedItem()), com.restaurant.model.enumtype.DishCategory.valueOfDisplayName((String)cb.getSelectedItem()));
                    refresh.run();
                } catch (Exception ex) { JOptionPane.showMessageDialog(panel, "Lỗi!"); }
            }
        });
        
        btnPrice.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(panel, "Vui lòng chọn món cần sửa!"); return; }
            Long id = (Long) model.getValueAt(r, 0);
            String oldCode = (String) model.getValueAt(r, 1);
            String oldName = (String) model.getValueAt(r, 2);
            String oldCat = (String) model.getValueAt(r, 3);
            String oldPrice = model.getValueAt(r, 4).toString().replace(",", "");

            JTextField tC = new JTextField(oldCode);
            JTextField tN = new JTextField(oldName);
            JTextField tP = new JTextField(oldPrice);
            JComboBox<String> cb = new JComboBox<>(new String[] { "Món khai vị", "Món chính", "Món tráng miệng", "Đồ uống", "Món thêm" });
            cb.setSelectedItem(oldCat);

            Object[] msg = { "Mã Món:", tC, "Tên Món:", tN, "Giá (VNĐ):", tP, "Loại:", cb };
            if (JOptionPane.showConfirmDialog(panel, msg, "Sửa Món Ăn", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    dishController.updateDish(new DishDTO(id, tC.getText(), tN.getText(), Double.parseDouble(tP.getText().replace(",", "")), (String)cb.getSelectedItem()), com.restaurant.model.enumtype.DishCategory.valueOfDisplayName((String)cb.getSelectedItem()));
                    refresh.run();
                    JOptionPane.showMessageDialog(panel, "Cập nhật thành công!");
                } catch (Exception ex) { JOptionPane.showMessageDialog(panel, "Lỗi cập nhật: " + ex.getMessage()); }
            }
        });

        btnDel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r != -1 && JOptionPane.showConfirmDialog(panel, "Xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try { dishController.deleteDish((Long)model.getValueAt(r, 0)); refresh.run(); } catch(Exception ex) {}
            }
        });

        panel.add(pnlTable, BorderLayout.CENTER);
        return panel;
    }

    /** Tạo Tab Quản lý nhân viên */
    private JPanel createEmployeeTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        JPanel pnlTable = new JPanel(new BorderLayout(0, 10));
        pnlTable.setBackground(Color.WHITE);
        pnlTable.setBorder(UIHelper.CARD_BORDER);

        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlActions.setBackground(Color.WHITE);
        JButton btnAdd = UIHelper.createStyledButton("Thêm NV", UIHelper.SUCCESS_COLOR, Color.WHITE);
        JButton btnRole = UIHelper.createStyledButton("Sửa nhân viên", UIHelper.SECONDARY_COLOR, Color.WHITE);
        JButton btnDel = UIHelper.createStyledButton("Xóa NV", UIHelper.DANGER_COLOR, Color.WHITE);
        pnlActions.add(btnAdd); pnlActions.add(btnRole); pnlActions.add(btnDel);
        pnlTable.add(pnlActions, BorderLayout.NORTH);

        String[] cols = { "Mã NV", "Họ Tên", "Chức Vụ", "Trạng Thái", "Lần đăng nhập" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        UIHelper.setupTable(table);
        pnlTable.add(new JScrollPane(table), BorderLayout.CENTER);

        Runnable refresh = () -> {
            model.setRowCount(0);
            List<Employee> emps = employeeController.getAllEmployees();
            for (Employee e : emps) model.addRow(new Object[] { e.getEmployeeCode(), e.getFullName(), e.getRole(), e.getStatus(), e.getLastLogin() });
        };
        refresh.run();

        // Button logic
        btnAdd.addActionListener(e -> {
            JTextField tC = new JTextField(); JTextField tN = new JTextField(); JPasswordField tP = new JPasswordField();
            JComboBox<String> cb = new JComboBox<>(new String[] { "Thu ngân", "Phục vụ", "Quản lý" });
            Object[] msg = { "Mã:", tC, "Họ Tên:", tN, "MK:", tP, "Chức vụ:", cb };
            if (JOptionPane.showConfirmDialog(panel, msg, "Thêm NV", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                if (employeeController.addEmployee(new Employee(tC.getText(), tN.getText(), new String(tP.getPassword()), (String)cb.getSelectedItem(), "Hoạt động"))) refresh.run();
            }
        });

        btnRole.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(panel, "Vui lòng chọn nhân viên cần sửa!"); return; }
            String code = (String) model.getValueAt(r, 0);
            Employee emp = employeeController.getEmployee(code);
            if (emp == null) return;

            JTextField tN = new JTextField(emp.getFullName());
            JPasswordField tP = new JPasswordField(emp.getPassword());
            JComboBox<String> cb = new JComboBox<>(new String[] { "Thu ngân", "Phục vụ", "Quản lý" });
            cb.setSelectedItem(emp.getRole());
            JComboBox<String> cbS = new JComboBox<>(new String[] { "Hoạt động", "Nghỉ việc" });
            cbS.setSelectedItem(emp.getStatus());

            Object[] msg = { "Mã NV (Không sửa):", new JLabel(code), "Họ Tên:", tN, "Mật khẩu:", tP, "Chức vụ:", cb, "Trạng thái:", cbS };
            if (JOptionPane.showConfirmDialog(panel, msg, "Sửa Nhân Viên", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                emp.setFullName(tN.getText());
                emp.setPassword(new String(tP.getPassword()));
                emp.setRole((String)cb.getSelectedItem());
                emp.setStatus((String)cbS.getSelectedItem());
                if (employeeController.updateEmployee(emp)) {
                    refresh.run();
                    JOptionPane.showMessageDialog(panel, "Cập nhật thành công!");
                } else {
                    JOptionPane.showMessageDialog(panel, "Lỗi cập nhật!");
                }
            }
        });

        btnDel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(panel, "Vui lòng chọn nhân viên cần xóa!"); return; }
            String code = (String) model.getValueAt(r, 0);
            if (JOptionPane.showConfirmDialog(panel, "Bạn có chắc chắn muốn cho nhân viên " + code + " nghỉ việc?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                if (employeeController.deleteEmployee(code)) {
                    refresh.run();
                    JOptionPane.showMessageDialog(panel, "Đã cập nhật trạng thái nhân viên thành 'Nghỉ việc'!");
                } else {
                    JOptionPane.showMessageDialog(panel, "Lỗi khi xóa nhân viên!");
                }
            }
        });

        panel.add(pnlTable, BorderLayout.CENTER);
        return panel;
    }

    /** Tạo Tab Cấu hình hệ thống và Nhật ký hoạt động */
    private JPanel createSystemTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        JPanel pnlLog = new JPanel(new BorderLayout(0, 10));
        pnlLog.setBackground(Color.WHITE);
        pnlLog.setBorder(UIHelper.CARD_BORDER);

        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlActions.setBackground(Color.WHITE);
        JButton btnRef = UIHelper.createStyledButton("Làm mới Log", UIHelper.SECONDARY_COLOR, Color.WHITE);
        JButton btnDel = UIHelper.createStyledButton("Xóa hết Log", UIHelper.DANGER_COLOR, Color.WHITE);
        pnlActions.add(btnRef); pnlActions.add(btnDel);
        pnlLog.add(pnlActions, BorderLayout.NORTH);

        JTextArea txtLog = new JTextArea();
        txtLog.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtLog.setEditable(false);
        pnlLog.add(new JScrollPane(txtLog), BorderLayout.CENTER);

        Runnable load = () -> {
            List<ActivityLog> logs = logController.getRecentLogs(100);
            StringBuilder sb = new StringBuilder();
            for (ActivityLog l : logs) sb.append(l.toString()).append("\n");
            txtLog.setText(sb.toString());
        };
        load.run();

        btnRef.addActionListener(e -> load.run());
        btnDel.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(panel, "Xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try { logController.deleteAllLogs(); load.run(); } catch(Exception ex) {}
            }
        });

        panel.add(pnlLog, BorderLayout.CENTER);
        return panel;
    }

    /** Tạo Tab Sơ đồ bàn ăn và Trạng thái bàn */
    private JPanel createTableTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        JPanel pnlGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        pnlGrid.setBackground(Color.WHITE);
        pnlGrid.setBorder(UIHelper.CARD_BORDER);

        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlActions.setBackground(Color.WHITE);
        JButton btnAdd = UIHelper.createStyledButton("Thêm Bàn", UIHelper.SUCCESS_COLOR, Color.WHITE);
        JButton btnRef = UIHelper.createStyledButton("Làm mới", UIHelper.SECONDARY_COLOR, Color.WHITE);
        pnlActions.add(btnAdd); pnlActions.add(btnRef);
        panel.add(pnlActions, BorderLayout.NORTH);

        Runnable refresh = () -> {
            pnlGrid.removeAll();
            List<com.restaurant.model.entity.DiningTable> tables = tableController.getAllTables();
            for (com.restaurant.model.entity.DiningTable t : tables) {
                Color bg = UIHelper.SUCCESS_COLOR; // Available
                if (t.getStatus() == com.restaurant.model.enumtype.TableStatus.OCCUPIED) bg = UIHelper.DANGER_COLOR;
                else if (t.getStatus() == com.restaurant.model.enumtype.TableStatus.RESERVED) bg = UIHelper.SECONDARY_COLOR;
                else if (t.getStatus() == com.restaurant.model.enumtype.TableStatus.OUT_OF_ORDER) bg = Color.GRAY;

                JButton btn = UIHelper.createStyledButton(t.getTableNo(), bg, Color.WHITE);
                btn.setPreferredSize(new Dimension(120, 100));
                btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
                btn.setToolTipText("Sức chứa: " + t.getCapacity() + " người - " + t.getStatus().getDisplayName());

                btn.addActionListener(e -> {
                    if (t.getStatus() == com.restaurant.model.enumtype.TableStatus.OCCUPIED) {
                        int confirm = JOptionPane.showConfirmDialog(panel, "Thanh toán và giải phóng " + t.getTableNo() + "?", "Thanh Toán", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            tableController.updateStatus(t.getId(), com.restaurant.model.enumtype.TableStatus.AVAILABLE);
                            btnRef.doClick();
                            return;
                        }
                    }

                    String[] options = { "Trống", "Có khách", "Đặt trước", "Sửa chữa", "Xóa bàn" };
                    int choice = JOptionPane.showOptionDialog(panel, "Cập nhật bàn " + t.getTableNo(), "Quản lý Bàn",
                            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
                    
                    if (choice == 4) { // Delete
                        if (JOptionPane.showConfirmDialog(panel, "Xóa bàn này?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                            tableController.deleteTable(t.getId());
                            btnRef.doClick();
                        }
                    } else if (choice >= 0) {
                        com.restaurant.model.enumtype.TableStatus newStatus = com.restaurant.model.enumtype.TableStatus.values()[choice];
                        tableController.updateStatus(t.getId(), newStatus);
                        btnRef.doClick();
                    }
                });
                pnlGrid.add(btn);
            }
            pnlGrid.revalidate();
            pnlGrid.repaint();
        };

        btnAdd.addActionListener(e -> {
            JTextField tN = new JTextField(); JTextField tC = new JTextField("4");
            Object[] msg = { "Số hiệu bàn (Ví dụ: Bàn 01):", tN, "Sức chứa:", tC };
            if (JOptionPane.showConfirmDialog(panel, msg, "Thêm Bàn Mới", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    tableController.addTable(tN.getText(), Integer.parseInt(tC.getText()));
                    refresh.run();
                } catch (Exception ex) { JOptionPane.showMessageDialog(panel, "Lỗi!"); }
            }
        });

        btnRef.addActionListener(e -> refresh.run());
        refresh.run();

        panel.add(new JScrollPane(pnlGrid), BorderLayout.CENTER);
        return panel;
    }
}
