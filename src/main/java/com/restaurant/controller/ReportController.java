package com.restaurant.controller;

import com.restaurant.service.ReportService;
import com.restaurant.service.impl.ReportServiceImpl;
import java.util.List;

/**
 * Controller quản lý việc trích xuất và cung cấp dữ liệu báo cáo thống kê.
 * Bao gồm doanh thu, đơn hàng, và phân tích các món ăn bán chạy.
 */
public class ReportController {
    private final ReportService reportService = new ReportServiceImpl();

    /**
     * Lấy tổng doanh thu của toàn hệ thống (không phân biệt thời gian).
     * 
     * @return Tổng doanh thu (Double).
     */
    public Double fetchTotalRevenue() {
        return reportService.getRevenue();
    }

    /**
     * Lấy danh sách các món ăn bán chạy nhất.
     * 
     * @return Danh sách mảng Object chứa tên món và số lượng bán được.
     */
    public List<Object[]> fetchTopSellingDishes() {
        return reportService.getTopSelling();
    }

    /**
     * Lấy tóm tắt tổng quát về số lượng đơn hàng.
     */
    public List<Object[]> fetchOrderSummary() {
        return reportService.getOrderSummary();
    }

    /**
     * Lấy dữ liệu doanh thu theo từng tháng trong một năm cụ thể.
     * 
     * @param year Năm cần xem báo cáo.
     */
    public List<Object[]> fetchMonthlyRevenue(int year) {
        return reportService.getMonthlyRevenue(year);
    }

    /**
     * Lấy dữ liệu doanh thu theo từng ngày trong một tháng và năm cụ thể.
     */
    public List<Object[]> fetchDailyRevenue(int month, int year) {
        return reportService.getDailyRevenue(month, year);
    }

    /**
     * Lấy tổng số lượng đơn hàng đã thực hiện thành công.
     */
    public Long fetchTotalOrders() {
        return reportService.getTotalOrders();
    }
}