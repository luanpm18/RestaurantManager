package com.restaurant.controller;

import com.restaurant.model.dto.FoodOrderDTO;
import com.restaurant.model.dto.OrderItemDTO;
import com.restaurant.model.entity.Dish;
import com.restaurant.dao.EmployeeDAO;
import com.restaurant.dao.impl.EmployeeDAOImpl;
import com.restaurant.model.entity.Customer;
import com.restaurant.model.entity.Employee;
import com.restaurant.model.entity.FoodOrder;
import com.restaurant.model.entity.OrderItem;
import com.restaurant.model.enumtype.OrderStatus;
import com.restaurant.service.CustomerService;
import com.restaurant.service.DishService;
import com.restaurant.service.OrderService;
import com.restaurant.service.impl.CustomerServiceImpl;
import com.restaurant.service.impl.DishServiceImpl;
import com.restaurant.service.impl.OrderServiceImpl;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller quản lý các đơn hàng (FoodOrder).
 * Xử lý các nghiệp vụ đặt món, thanh toán, tính toán doanh thu và quản lý trạng thái đơn hàng.
 */
public class FoodOrderController {
    private OrderService orderService = new OrderServiceImpl();

    /**
     * Lấy danh sách tất cả các đơn hàng dưới dạng DTO để hiển thị.
     * 
     * @return Danh sách FoodOrderDTO.
     */
    public List<FoodOrderDTO> getAllOrders() {
        return orderService.getAllOrders().stream()
                .map(o -> new FoodOrderDTO(
                        o.getId(),
                        o.getOrderNo(),
                        o.getOrderDate(),
                        o.getCustomer() != null ? o.getCustomer().getFullName() : "Khách lẻ",
                        o.getTotalAmount(),
                        o.getStatus() != null ? o.getStatus().getDisplayName() : "N/A"
                ))
                .collect(Collectors.toList());
    }

    /**
     * Thực hiện đặt món ăn (Place Order).
     * Hỗ trợ cả đơn hàng tại bàn và đơn hàng mang về.
     * 
     * @param itemDTOs Danh sách các món ăn được chọn.
     * @param totalAmount Tổng tiền của đơn hàng.
     * @param phone Số điện thoại khách hàng (để tích điểm).
     * @param name Tên khách hàng.
     * @param employeeCode Mã nhân viên thực hiện (thu ngân).
     * @param tableId ID của bàn (null nếu là mang về).
     */
    public void placeOrder(List<OrderItemDTO> itemDTOs, Double totalAmount, String phone, String name, String employeeCode, Long tableId) {
        DishService dishService = new DishServiceImpl();
        CustomerService customerService = new CustomerServiceImpl();
        EmployeeDAO employeeDAO = new EmployeeDAOImpl();
        com.restaurant.service.TableService tableService = new com.restaurant.service.impl.TableServiceImpl();
        
        FoodOrder order = new FoodOrder();
        order.setOrderNo("ORD-" + System.currentTimeMillis());
        order.setOrderDate(LocalDate.now());
        order.setTotalAmount(totalAmount);
        
        // Kiểm tra xem là đơn mang về hay tại bàn
        boolean isTakeaway = (tableId == null);
        if (isTakeaway) {
            // Đơn mang về mặc định là đã thanh toán
            order.setStatus(OrderStatus.PAID);
        } else {
            // Đơn tại bàn mặc định là chưa thanh toán
            order.setStatus(OrderStatus.UNPAID);
        }

        // Gán nhân viên thực hiện đơn hàng
        if (employeeCode != null) {
            String trimmedCode = employeeCode.trim();
            Employee cashier = employeeDAO.getEmployeeByCode(trimmedCode);
            if (cashier != null) {
                order.setCashier(cashier);
            }
        }

        // Xử lý thông tin khách hàng để tích điểm
        if (phone != null && !phone.trim().isEmpty()) {
            Customer customer = customerService.getOrCreateCustomer(phone, name);
            order.setCustomer(customer);
        }

        // Thêm các món ăn vào đơn hàng
        for (OrderItemDTO dto : itemDTOs) {
            OrderItem item = new OrderItem();
            Dish dish = dishService.getDishById(dto.getDishId());
            item.setDish(dish);
            item.setOrder(order);
            item.setQuantity(dto.getQuantity());
            item.setPriceAtOrder(dto.getUnitPrice());
            order.getItems().add(item);
        }

        // Cập nhật trạng thái bàn nếu là đơn tại bàn
        if (tableId != null) {
            com.restaurant.model.entity.DiningTable table = tableService.getTableById(tableId);
            if (table != null) {
                order.setTable(table);
                tableService.updateTableStatus(tableId, com.restaurant.model.enumtype.TableStatus.OCCUPIED);
            }
        }

        // Lưu đơn hàng vào database
        orderService.placeOrder(order);

        // Nếu là mang về và có khách hàng -> Cập nhật điểm và hạng ngay lập tức
        if (isTakeaway && order.getCustomer() != null) {
            customerService.updatePointsAndRank(order.getCustomer().getId(), totalAmount);
        }
    }

    /**
     * Lấy tổng doanh thu trong ngày của một nhân viên cụ thể.
     */
    public Double getShiftSales(String employeeCode) {
        return orderService.getDailySalesByEmployee(employeeCode);
    }

    /**
     * Lấy tổng số đơn hàng đã thực hiện trong ngày của một nhân viên.
     */
    public Long getShiftOrderCount(String employeeCode) {
        return orderService.countDailyOrdersByEmployee(employeeCode);
    }

    /**
     * Lấy tổng doanh thu toàn hệ thống trong ngày.
     */
    public Double getGlobalSales() {
        return orderService.getGlobalDailySales();
    }

    /**
     * Lấy tổng số đơn hàng toàn hệ thống trong ngày.
     */
    public Long getGlobalOrderCount() {
        return orderService.getGlobalDailyOrderCount();
    }

    /**
     * Lấy danh sách các đơn hàng chưa thanh toán (UNPAID hoặc PENDING).
     * Dùng cho giao diện thanh toán.
     */
    public List<FoodOrder> getUnpaidOrders() {
        List<FoodOrder> all = orderService.getAllOrders();
        
        List<FoodOrder> unpaid = all.stream()
                .filter(o -> o.getStatus() == OrderStatus.UNPAID || o.getStatus() == OrderStatus.PENDING)
                .sorted((o1, o2) -> o2.getOrderDate().compareTo(o1.getOrderDate())) // Mới nhất lên đầu
                .collect(Collectors.toList());
        
        return unpaid;
    }

    /**
     * Hoàn tất quá trình thanh toán cho đơn hàng tại bàn.
     * Cập nhật trạng thái đơn hàng, tích điểm cho khách và giải phóng bàn.
     * 
     * @param orderId ID của đơn hàng cần thanh toán.
     */
    public void completePaymentById(Long orderId) {
        OrderService orderService = new OrderServiceImpl();
        com.restaurant.service.TableService tableService = new com.restaurant.service.impl.TableServiceImpl();
        CustomerService customerService = new com.restaurant.service.impl.CustomerServiceImpl();

        // Tìm đơn hàng trong cơ sở dữ liệu
        List<FoodOrder> all = orderService.getAllOrders();
        FoodOrder order = all.stream()
                .filter(o -> o.getId().equals(orderId))
                .findFirst().orElse(null);

        if (order != null) {
            // 1. Cập nhật trạng thái đơn hàng thành PAID
            order.setStatus(OrderStatus.PAID);
            orderService.placeOrder(order);

            // 2. Cập nhật tích lũy điểm thưởng cho khách hàng
            if (order.getCustomer() != null) {
                customerService.updatePointsAndRank(order.getCustomer().getId(), order.getTotalAmount());
            }

            // 3. Giải phóng bàn, chuyển sang trạng thái TRỐNG (AVAILABLE)
            if (order.getTable() != null) {
                tableService.updateTableStatus(order.getTable().getId(), com.restaurant.model.enumtype.TableStatus.AVAILABLE);
            }
        }
    }
}