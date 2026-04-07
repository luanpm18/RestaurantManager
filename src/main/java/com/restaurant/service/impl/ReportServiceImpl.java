package com.restaurant.service.impl;
import com.restaurant.dao.ReportDAO;
import com.restaurant.dao.impl.ReportDAOImpl;
import com.restaurant.service.ReportService;
import java.util.List;

/**
 * Triển khai các nghiệp vụ báo cáo và thống kê doanh thu.
 */
public class ReportServiceImpl implements ReportService {
    private ReportDAO reportDAO = new ReportDAOImpl();

    /** Lấy tổng doanh thu toàn hệ thống */
    @Override
    public Double getRevenue() {
        return reportDAO.getTotalRevenue();
    }
    /** Lấy danh sách 5 món ăn bán chạy nhất */
    @Override
    public List<Object[]> getTopSelling() {
        return reportDAO.getTopSellingDishes(5);
    }
    /** Thống kê doanh thu theo từng tháng trong năm */
    @Override
    public List<Object[]> getMonthlyRevenue(int year) {
        return reportDAO.getRevenueByMonth(year);
    }
    /** Thống kê doanh thu từng ngày trong tháng */
    @Override
    public List<Object[]> getDailyRevenue(int month, int year) {
        return reportDAO.getRevenueByDay(month, year);
    }
    /** Thống kê số lượng đơn hàng theo trạng thái (CHỜ, ĐÃ TT, HỦY) */
    @Override
    public List<Object[]> getOrderSummary() {
        return reportDAO.getOrderCountByStatus();
    }
    /** Tính tổng số lượng đơn hàng đã thực hiện */
    @Override
    public Long getTotalOrders() {
        return reportDAO.getTotalOrders();
    }
}