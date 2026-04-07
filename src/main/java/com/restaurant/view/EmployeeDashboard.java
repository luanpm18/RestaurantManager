package com.restaurant.view;

import com.restaurant.controller.DishController;
import com.restaurant.model.dto.DishDTO;
import com.restaurant.controller.ActivityLogController;
import com.restaurant.controller.CustomerController;
import com.restaurant.controller.FoodOrderController;
import com.restaurant.model.dto.CustomerDTO;
import com.restaurant.model.dto.OrderItemDTO;
import com.restaurant.model.entity.Employee;
import com.restaurant.util.UIHelper;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Giao diện dành cho Nhân viên Thu ngân (Employee Dashboard).
 * Hỗ trợ các chức năng: Bán hàng (POS), Quản lý bàn, Thanh toán, và Quản lý khách hàng.
 */
public class EmployeeDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private DishController dishController;
    private FoodOrderController foodOrderController;
    private CustomerController customerController;
    private com.restaurant.controller.TableController tableController;
    private JComboBox<com.restaurant.model.entity.DiningTable> cbTable;
    private DefaultTableModel orderModel;
    private DefaultTableModel customerModel;
    private Double totalOrderValue = 0.0;
    private JLabel lblTotal;
    private String currentCashier;
    private Employee currentEmployee;
    private JTextArea txtShiftSummary;

    public EmployeeDashboard(Employee emp) {
        this.currentEmployee = emp;
        this.currentCashier = emp.getFullName();
        dishController = new DishController();
        foodOrderController = new FoodOrderController();
        customerController = new CustomerController();
        tableController = new com.restaurant.controller.TableController();

        setTitle("Hệ Thống Thu Ngân - " + currentCashier);
        setSize(1300, 850);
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
        
        tabbedPane.addTab("  Bán Hàng / POS  ", createPOSPanel());
        tabbedPane.addTab("  Thanh Toán  ", createPaymentPanel());
        tabbedPane.addTab("  Khách Hàng  ", createCustomerPanel());
        tabbedPane.addTab("  Chốt Ca / Cá Nhân  ", createShiftPanel());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(UIHelper.SECONDARY_COLOR);
        pnlHeader.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblTitle = new JLabel("NHÂN VIÊN: " + currentCashier.toUpperCase());
        lblTitle.setFont(UIHelper.FONT_SUBHEADER);
        lblTitle.setForeground(Color.WHITE);
        pnlHeader.add(lblTitle, BorderLayout.WEST);

        JButton btnLogout = UIHelper.createStyledButton("Đăng Xuất", UIHelper.DANGER_COLOR, Color.WHITE);
        btnLogout.addActionListener(e -> {
            new ActivityLogController().logAction(currentCashier, "Đăng xuất", "Đăng xuất từ Employee Dashboard");
            new LoginForm().setVisible(true);
            this.dispose();
        });
        pnlHeader.add(btnLogout, BorderLayout.EAST);

        return pnlHeader;
    }

    private JPanel createPOSPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        // LEFT: Menu Area
        JPanel pnlLeft = new JPanel(new BorderLayout(10, 10));
        pnlLeft.setBackground(Color.WHITE);
        pnlLeft.setBorder(BorderFactory.createCompoundBorder(
            UIHelper.CARD_BORDER,
            BorderFactory.createTitledBorder(null, "THỰC ĐƠN", TitledBorder.LEFT, TitledBorder.TOP, UIHelper.FONT_BOLD, UIHelper.PRIMARY_COLOR)
        ));

        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlSearch.setBackground(Color.WHITE);
        
        JTextField txtSearch = new JTextField(15);
        txtSearch.setPreferredSize(new Dimension(200, 35));
        pnlSearch.add(new JLabel("Tìm món:"));
        pnlSearch.add(txtSearch);
        
        pnlSearch.add(new JLabel("SL:"));
        JSpinner spinQty = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        spinQty.setPreferredSize(new Dimension(60, 35));
        pnlSearch.add(spinQty);

        JButton btnAdd = UIHelper.createStyledButton("THÊM MÓN", UIHelper.SECONDARY_COLOR, Color.WHITE);
        pnlSearch.add(btnAdd);

        pnlSearch.add(new JLabel("Bàn:"));
        cbTable = new JComboBox<>();
        cbTable.setPreferredSize(new Dimension(150, 35));
        refreshAvailableTables();
        pnlSearch.add(cbTable);
        
        pnlLeft.add(pnlSearch, BorderLayout.NORTH);

        String[] menuCols = {"ID", "Mã", "Tên món", "Giá (VNĐ)"};
        DefaultTableModel menuModel = new DefaultTableModel(menuCols, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        try {
            List<DishDTO> dishes = dishController.getAvailableMenu();
            for (DishDTO d : dishes) menuModel.addRow(new Object[]{d.getId(), d.getDishCode(), d.getDishName(), d.getUnitPrice()});
        } catch (Exception e) {}

        JTable tableMenu = new JTable(menuModel);
        UIHelper.setupTable(tableMenu);
        tableMenu.getColumnModel().getColumn(0).setMinWidth(0); tableMenu.getColumnModel().getColumn(0).setMaxWidth(0);
        
        // Search Filter
        javax.swing.table.TableRowSorter<DefaultTableModel> sorter = new javax.swing.table.TableRowSorter<>(menuModel);
        tableMenu.setRowSorter(sorter);
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            private void filter() {
                String t = txtSearch.getText();
                if (t.trim().isEmpty()) sorter.setRowFilter(null);
                else sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(t), 2));
            }
        });

        pnlLeft.add(new JScrollPane(tableMenu), BorderLayout.CENTER);
        
        Runnable addAction = () -> {
            int[] rows = tableMenu.getSelectedRows();
            if (rows.length == 0) return;
            int qty = (int) spinQty.getValue();
            for (int r : rows) {
                int mR = tableMenu.convertRowIndexToModel(r);
                String name = (String) menuModel.getValueAt(mR, 2);
                Double price = (Double) menuModel.getValueAt(mR, 3);
                Long id = (Long) menuModel.getValueAt(mR, 0);
                
                boolean exists = false;
                for (int i = 0; i < orderModel.getRowCount(); i++) {
                    if (orderModel.getValueAt(i, 0).equals(name)) {
                        int currentQty = (int) orderModel.getValueAt(i, 1) + qty;
                        orderModel.setValueAt(currentQty, i, 1);
                        orderModel.setValueAt(currentQty * price, i, 3);
                        exists = true; break;
                    }
                }
                if (!exists) orderModel.addRow(new Object[]{name, qty, price, qty * price, id});
            }
            calculateTotal(); spinQty.setValue(1);
        };
        btnAdd.addActionListener(e -> addAction.run());
        tableMenu.addMouseListener(new java.awt.event.MouseAdapter() { public void mouseClicked(java.awt.event.MouseEvent evt) { if (evt.getClickCount() == 2) addAction.run(); } });

        panel.add(pnlLeft, BorderLayout.CENTER);

        // RIGHT: Receipt Area
        JPanel pnlRight = new JPanel(new BorderLayout(10, 10));
        pnlRight.setPreferredSize(new Dimension(480, 0));
        pnlRight.setBackground(new Color(248, 249, 250));
        pnlRight.setBorder(BorderFactory.createCompoundBorder(
            UIHelper.CARD_BORDER,
            BorderFactory.createTitledBorder(null, "HÓA ĐƠN HIỆN TẠI", TitledBorder.LEFT, TitledBorder.TOP, UIHelper.FONT_BOLD, UIHelper.DANGER_COLOR)
        ));

        String[] orderCols = {"Tên món", "SL", "Đơn Giá", "Thành Tiền", "DishID"};
        orderModel = new DefaultTableModel(orderCols, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        JTable tableOrder = new JTable(orderModel);
        UIHelper.setupTable(tableOrder);
        tableOrder.getColumnModel().getColumn(4).setMinWidth(0); tableOrder.getColumnModel().getColumn(4).setMaxWidth(0);
        
        pnlRight.add(new JScrollPane(tableOrder), BorderLayout.CENTER);

        JPanel pnlCheckout = new JPanel(new BorderLayout(10, 10));
        pnlCheckout.setBackground(new Color(248, 249, 250));
        pnlCheckout.setBorder(new EmptyBorder(15, 0, 0, 0));

        lblTotal = new JLabel("Tổng: 0 VNĐ", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTotal.setForeground(UIHelper.DANGER_COLOR);
 
        // Nút xóa món ăn: để nhân viên có thể sửa sai nếu lỡ bấm nhầm món
        JButton btnRemoveItem = UIHelper.createStyledButton("XÓA MÓN ĐÃ CHỌN", UIHelper.DANGER_COLOR, Color.WHITE);
        btnRemoveItem.setPreferredSize(new Dimension(0, 40));
        btnRemoveItem.addActionListener(e -> {
            int selectedRow = tableOrder.getSelectedRow();
            if (selectedRow != -1) {
                // Xóa dòng được chọn ra khỏi bảng hóa đơn
                orderModel.removeRow(selectedRow);
                // Cập nhật lại tổng giá trị đơn hàng sau khi xóa
                calculateTotal();
            } else {
                // Hiển thị thông báo nhắc nhở nếu chưa chọn món
                JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần xóa ra khỏi hóa đơn!");
            }
        });
 
        JPanel pnlTotalContainer = new JPanel(new BorderLayout(5, 5));
        pnlTotalContainer.setOpaque(false);
        pnlTotalContainer.add(btnRemoveItem, BorderLayout.NORTH);
        pnlTotalContainer.add(lblTotal, BorderLayout.CENTER);
 
        pnlCheckout.add(pnlTotalContainer, BorderLayout.NORTH);

        JButton btnPay = UIHelper.createStyledButton("LÊN ĐƠN (GỬI BẾP)", UIHelper.PRIMARY_COLOR, Color.WHITE);
        btnPay.setPreferredSize(new Dimension(0, 60));
        btnPay.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnPay.addActionListener(e -> processCheckout());
        pnlCheckout.add(btnPay, BorderLayout.CENTER);

        pnlRight.add(pnlCheckout, BorderLayout.SOUTH);

        panel.add(pnlRight, BorderLayout.EAST);
        return panel;
    }

    private void calculateTotal() {
        totalOrderValue = 0.0;
        for (int i = 0; i < orderModel.getRowCount(); i++) totalOrderValue += (Double) orderModel.getValueAt(i, 3);
        lblTotal.setText(String.format("Tổng: %,.0f VNĐ", totalOrderValue));
    }

    private void refreshAvailableTables() {
        if (cbTable != null) {
            cbTable.removeAllItems();
            cbTable.addItem(null); // Option for Takeaway
            List<com.restaurant.model.entity.DiningTable> tables = tableController.getAllTables();
            for (com.restaurant.model.entity.DiningTable t : tables) {
                if (t.getStatus() == com.restaurant.model.enumtype.TableStatus.AVAILABLE) {
                    cbTable.addItem(t);
                }
            }
        }
    }

    /** Xử lý logic khi bấm nút Lên đơn/Thanh toán */
    private void processCheckout() {
        if (orderModel.getRowCount() == 0) { JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!"); return; }

        JDialog dialog = new JDialog(this, "Thanh Toán & Áp Dụng Chiết Khấu", true);
        dialog.setSize(450, 390);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(Color.WHITE);
        
        JPanel pnlMain = new JPanel(new BorderLayout(15, 15));
        pnlMain.setBackground(Color.WHITE);
        pnlMain.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel pnlInput = new JPanel(new BorderLayout(10, 10));
        pnlInput.setBackground(Color.WHITE);
        
        JPanel pnlFields = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlFields.setBackground(Color.WHITE);
        JTextField txtPhone = new JTextField();
        JTextField txtName = new JTextField();
        pnlFields.add(new JLabel("Số điện thoại:")); pnlFields.add(txtPhone);
        pnlFields.add(new JLabel("Tên khách hàng:")); pnlFields.add(txtName);
        
        JButton btnCheck = UIHelper.createStyledButton("Kiểm tra SĐT", UIHelper.SECONDARY_COLOR, Color.WHITE);
        
        pnlInput.add(pnlFields, BorderLayout.CENTER);
        pnlInput.add(btnCheck, BorderLayout.SOUTH);
        
        JPanel pnlSummary = new JPanel(new GridLayout(4, 1, 5, 5));
        pnlSummary.setBackground(Color.WHITE);
        pnlSummary.setBorder(BorderFactory.createTitledBorder("Nhấn vào 'Kiểm tra SĐT' để xem chiết khấu"));
        
        JLabel lblOriginalTotal = new JLabel(String.format("Tổng tiền gốc: %,.0f VNĐ", totalOrderValue));
        JLabel lblCustomerTier = new JLabel("Hạng: Khách mới (Giảm 0%)");
        JLabel lblDiscountAmt = new JLabel("Số tiền được giảm: 0 VNĐ");
        JLabel lblFinalTotal = new JLabel(String.format("THỰC THU: %,.0f VNĐ", totalOrderValue));
        lblFinalTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblFinalTotal.setForeground(UIHelper.DANGER_COLOR);
        
        pnlSummary.add(lblOriginalTotal);
        pnlSummary.add(lblCustomerTier);
        pnlSummary.add(lblDiscountAmt);
        pnlSummary.add(lblFinalTotal);
        
        // Mảng để lưu trữ giá trị sẽ dùng khi thanh toán
        final Double[] finalAmount = {totalOrderValue};
        final String[] custNameRef = {"Khách lẻ"};
        
        btnCheck.addActionListener(e -> {
            String phone = txtPhone.getText().trim();
            if (phone.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Vui lòng nhập SĐT!");
                return;
            }
            com.restaurant.model.entity.Customer c = customerController.getCustomerByPhone(phone);
            if (c != null) {
                txtName.setText(c.getFullName());
                custNameRef[0] = c.getFullName();
                
                double discountRate = 0.0;
                String rankName = "Khách mới";
                
                if (c.getCustomerType() == com.restaurant.model.enumtype.CustomerType.VIP) {
                    discountRate = 0.10; // Giảm 10%
                    rankName = "VIP";
                } else if (c.getCustomerType() == com.restaurant.model.enumtype.CustomerType.REGULAR) {
                    discountRate = 0.05; // Giảm 5%
                    rankName = "Thân thiết";
                }
                
                double discountAmt = totalOrderValue * discountRate;
                finalAmount[0] = totalOrderValue - discountAmt;
                
                lblCustomerTier.setText(String.format("Hạng: Khách %s (Giảm %.0f%%)", rankName, discountRate * 100));
                lblDiscountAmt.setText(String.format("Số tiền được giảm: - %,.0f VNĐ", discountAmt));
                lblFinalTotal.setText(String.format("THỰC THU: %,.0f VNĐ", finalAmount[0]));
            } else {
                JOptionPane.showMessageDialog(dialog, "Khách hàng mới! Tự động lên hạng sau khi mua hàng.");
                lblCustomerTier.setText("Hạng: Khách mới (Giảm 0%)");
                lblDiscountAmt.setText("Số tiền được giảm: 0 VNĐ");
                finalAmount[0] = totalOrderValue;
                lblFinalTotal.setText(String.format("THỰC THU: %,.0f VNĐ", finalAmount[0]));
            }
        });
        
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        pnlButtons.setBackground(Color.WHITE);
        JButton btnSubmit = UIHelper.createStyledButton("LÊN ĐƠN", UIHelper.SUCCESS_COLOR, Color.WHITE);
        JButton btnCancel = UIHelper.createStyledButton("HỦY BỎ", UIHelper.DANGER_COLOR, Color.WHITE);
        pnlButtons.add(btnSubmit); pnlButtons.add(btnCancel);
        
        btnCancel.addActionListener(e -> dialog.dispose());
        
        btnSubmit.addActionListener(e -> {
            String phone = txtPhone.getText().trim();
            String name = txtName.getText().trim();
            if (name.isEmpty() && !phone.isEmpty()) name = custNameRef[0];
            else if (name.isEmpty()) name = "Khách lẻ";
            
            List<OrderItemDTO> items = new ArrayList<>();
            for (int i = 0; i < orderModel.getRowCount(); i++) {
                items.add(new OrderItemDTO((Long)orderModel.getValueAt(i, 4), (String)orderModel.getValueAt(i, 0), (Integer)orderModel.getValueAt(i, 1), (Double)orderModel.getValueAt(i, 2)));
            }
            
            try {
                com.restaurant.model.entity.DiningTable selectedTable = (com.restaurant.model.entity.DiningTable) cbTable.getSelectedItem();
                Long tableId = (selectedTable != null) ? selectedTable.getId() : null;
                
                // Lưu hóa đơn với số tiền ĐÃ GIẢM GIÁ (finalAmount[0])
                foodOrderController.placeOrder(items, finalAmount[0], phone, name, currentEmployee.getEmployeeCode(), tableId);
                
                orderModel.setRowCount(0); 
                calculateTotal(); 
                refreshCustomerTable(); 
                refreshShiftData(); 
                refreshAvailableTables();
                
                dialog.dispose(); // Đóng popup
                
                if (tableId == null) {
                    JOptionPane.showMessageDialog(this, "THANH TOÁN THÀNH CÔNG!\nĐơn mang về đã được hệ thống tính vào doanh thu.");
                } else {
                    JOptionPane.showMessageDialog(this, "GỬI ĐƠN THÀNH CÔNG!\nXin mời hướng dẫn khách vào bàn.");
                }
            } catch (Exception ex) { 
                JOptionPane.showMessageDialog(dialog, "Lỗi khi lưu đơn: " + ex.getMessage()); 
                ex.printStackTrace(); 
            }
        });
        
        pnlMain.add(pnlInput, BorderLayout.NORTH);
        pnlMain.add(pnlSummary, BorderLayout.CENTER);
        pnlMain.add(pnlButtons, BorderLayout.SOUTH);
        
        dialog.add(pnlMain);
        dialog.setVisible(true);
    }

    private void refreshCustomerTable() {
        if (customerModel != null) {
            customerModel.setRowCount(0);
            try {
                List<CustomerDTO> updated = customerController.getAll();
                for (CustomerDTO c : updated) customerModel.addRow(new Object[]{c.getCustomerCode(), c.getFullName(), c.getPhone(), c.getPoints(), c.getRank()});
            } catch (Exception e) {}
        }
    }

    /** Tạo Tab Quản lý thông tin khách hàng và điểm tích lũy */
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        String[] cols = {"Mã KH", "Họ Tên", "SĐT", "Điểm", "Hạng"};
        customerModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        refreshCustomerTable();

        JTable table = new JTable(customerModel);
        UIHelper.setupTable(table);
        
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBackground(Color.WHITE);
        pnlTable.setBorder(UIHelper.CARD_BORDER);
        pnlTable.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(pnlTable, BorderLayout.CENTER);

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        pnlButtons.setBackground(UIHelper.BG_COLOR);
        JButton btnRef = UIHelper.createStyledButton("Làm mới", UIHelper.SECONDARY_COLOR, Color.WHITE);
        JButton btnSync = UIHelper.createStyledButton("Cập nhật hạng", UIHelper.WARNING_COLOR, Color.WHITE);
        pnlButtons.add(btnRef); pnlButtons.add(btnSync);
        panel.add(pnlButtons, BorderLayout.NORTH);

        btnRef.addActionListener(e -> refreshCustomerTable());
        btnSync.addActionListener(e -> { customerController.syncRanks(); refreshCustomerTable(); });

        return panel;
    }

    private void refreshShiftData() {
        if (txtShiftSummary != null && currentEmployee != null) {
            Double sales = foodOrderController.getGlobalSales();
            Long count = foodOrderController.getGlobalOrderCount();
            StringBuilder sb = new StringBuilder();
            sb.append("\n\n   === BÁO CÁO CA TRỰC ===\n\n");
            sb.append("   Nhân viên: ").append(currentCashier).append("\n");
            sb.append("   Ngày: ").append(java.time.LocalDate.now()).append("\n\n");
            sb.append(String.format("   Tổng số hóa đơn: %d\n", count));
            sb.append(String.format("   Tổng doanh thu: %,.0f VNĐ\n\n", sales));
            sb.append("   ======================");
            txtShiftSummary.setText(sb.toString());
        }
    }

    /** Tạo Tab Báo cáo nhanh doanh thu ca trực của nhân viên */
    private JPanel createShiftPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        txtShiftSummary = new JTextArea();
        txtShiftSummary.setFont(new Font("Consolas", Font.BOLD, 22));
        txtShiftSummary.setEditable(false);
        txtShiftSummary.setBackground(Color.WHITE);
        txtShiftSummary.setBorder(UIHelper.CARD_BORDER);
        
        refreshShiftData();
        panel.add(txtShiftSummary, BorderLayout.CENTER);
        
        JButton btnRef = UIHelper.createStyledButton("CẬP NHẬT DỮ LIỆU", UIHelper.SECONDARY_COLOR, Color.WHITE);
        btnRef.addActionListener(e -> refreshShiftData());
        panel.add(btnRef, BorderLayout.SOUTH);
        
        return panel;
    }

    /** Tạo Tab Thanh toán: Hiển thị danh sách các bàn chưa thanh toán để kết đơn */
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(UIHelper.BG_COLOR);
        panel.setBorder(UIHelper.MARGIN_20);

        String[] cols = {"Bàn", "Khách hàng", "Tổng tiền", "Thời gian", "OrderID"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        JTable table = new JTable(model);
        UIHelper.setupTable(table);
        table.getColumnModel().getColumn(4).setMinWidth(0); table.getColumnModel().getColumn(4).setMaxWidth(0);

        Runnable refresh = () -> {
            System.out.println("EmployeeDashboard: [UI] Refreshing Unpaid Orders list...");
            model.setRowCount(0);
            List<com.restaurant.model.entity.FoodOrder> unpaid = foodOrderController.getUnpaidOrders();
            System.out.println("EmployeeDashboard: [UI] Found " + (unpaid != null ? unpaid.size() : 0) + " unpaid orders to display.");
            for (com.restaurant.model.entity.FoodOrder o : unpaid) {
                model.addRow(new Object[]{
                    (o.getTable() != null ? o.getTable().getTableNo() : "Mang về"),
                    (o.getCustomer() != null ? o.getCustomer().getFullName() : "Khách lẻ"),
                    o.getTotalAmount(),
                    o.getOrderDate(),
                    o.getId() // Dùng Order ID thay vì Table ID
                });
            }
        };

        JButton btnPay = UIHelper.createStyledButton("THANH TOÁN & TRẢ BÀN", UIHelper.SUCCESS_COLOR, Color.WHITE);
        btnPay.setFont(UIHelper.FONT_BOLD);
        btnPay.setPreferredSize(new Dimension(250, 50));
        btnPay.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(panel, "Chọn đơn hàng cần thanh toán!"); return; }
            Long orderId = (Long) model.getValueAt(row, 4);
            
            if (JOptionPane.showConfirmDialog(panel, "Xác nhận thanh toán hóa đơn này?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                foodOrderController.completePaymentById(orderId);
                refresh.run();
                refreshAvailableTables();
                refreshShiftData();
                refreshCustomerTable();
                JOptionPane.showMessageDialog(panel, "Thanh toán thành công!");
            }
        });

        JButton btnRef = UIHelper.createStyledButton("Làm mới", UIHelper.SECONDARY_COLOR, Color.WHITE);
        btnRef.addActionListener(e -> refresh.run());

        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        pnlTop.setBackground(UIHelper.BG_COLOR);
        pnlTop.add(btnRef); pnlTop.add(btnPay);
        
        panel.add(pnlTop, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Auto refresh when tab selected
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 1) refresh.run();
        });

        refresh.run();
        return panel;
    }
}
