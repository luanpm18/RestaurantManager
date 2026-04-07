package com.restaurant.util;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Lớp tiện ích hỗ trợ thiết kế giao diện (UI).
 * Cung cấp các cấu hình về màu sắc, font chữ và các phương thức tạo thành phần giao diện chuẩn.
 */
public class UIHelper {
    // --- PALETTE ---
    public static final Color PRIMARY_COLOR = new Color(44, 62, 80);    // Dark Navy
    public static final Color SECONDARY_COLOR = new Color(52, 152, 219); // Bright Blue
    public static final Color SUCCESS_COLOR = new Color(46, 204, 113);   // Emerald
    public static final Color DANGER_COLOR = new Color(231, 76, 60);     // Alizarin
    public static final Color WARNING_COLOR = new Color(241, 196, 15);   // Sunflower
    public static final Color BG_COLOR = new Color(245, 246, 250);       // Cloud White
    public static final Color CARD_BG = Color.WHITE;
    public static final Color TEXT_COLOR = new Color(44, 62, 80);

    // --- FONTS ---
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBHEADER = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);

    // --- BORDERS ---
    public static final Border MARGIN_10 = new EmptyBorder(10, 10, 10, 10);
    public static final Border MARGIN_20 = new EmptyBorder(20, 20, 20, 20);
    public static final Border CARD_BORDER = new LineBorder(new Color(220, 221, 225), 1, true);

    /**
     * Tạo một JButton được tùy chỉnh phong cách hiện đại.
     * 
     * @param text Văn bản hiển thị trên nút.
     * @param bg Màu nền của nút.
     * @param fg Màu chữ của nút.
     * @return Đối tượng JButton đã được định dạng.
     */
    public static JButton createStyledButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(new CompoundBorder(new LineBorder(bg.darker(), 1), new EmptyBorder(10, 20, 10, 20)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(bg.brighter()); // Hiệu ứng hover: làm sáng màu nền
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(bg); // Trở lại màu gốc
            }
        });
        return btn;
    }

    // --- TABLES ---
    /**
     * Thiết lập định dạng chuẩn cho JTable để đồng bộ giao diện toàn ứng dụng.
     * 
     * @param table Đối tượng bảng cần định dạng.
     */
    public static void setupTable(JTable table) {
        table.setFont(FONT_NORMAL);
        table.setRowHeight(35);
        table.setGridColor(new Color(240, 240, 240));
        table.setSelectionBackground(new Color(232, 241, 250));
        table.setSelectionForeground(TEXT_COLOR);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BOLD);
        header.setBackground(Color.WHITE);
        header.setForeground(PRIMARY_COLOR);
        header.setPreferredSize(new Dimension(0, 40));
        ((DefaultTableCellRenderer)header.getDefaultRenderer()).setHorizontalAlignment(JLabel.LEFT);
    }

    // --- CARDS ---
    /**
     * Tạo một bảng thông tin (Card) hiển thị số liệu thống kê.
     * 
     * @param title Tiêu đề của card (ví dụ: Tổng doanh thu).
     * @param value Giá trị hiển thị (ví dụ: 10,000,000 VNĐ).
     * @param accentColor Màu sắc nhấn chính cho giá trị.
     * @return JPanel chứa giao diện của thẻ card.
     */
    public static JPanel createCard(String title, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(CARD_BG);
        card.setBorder(new CompoundBorder(CARD_BORDER, new EmptyBorder(15, 20, 15, 20)));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_SMALL);
        lblTitle.setForeground(Color.GRAY);
        
        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblValue.setForeground(accentColor);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        return card;
    }
}
