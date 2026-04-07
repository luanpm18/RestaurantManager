package com.restaurant.controller;

import com.restaurant.model.dto.CustomerDTO;
import com.restaurant.model.entity.Customer;
import com.restaurant.service.CustomerService;
import com.restaurant.service.impl.CustomerServiceImpl;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller quản lý thông tin khách hàng.
 * Cung cấp các chức năng xem danh sách, thêm mới, xóa và đồng bộ hạng khách hàng.
 */
public class CustomerController {
    private final CustomerService customerService = new CustomerServiceImpl();

    /**
     * Lấy danh sách tất cả khách hàng dưới dạng DTO.
     */
    public List<CustomerDTO> getAll() {
        return customerService.getAllCustomers().stream()
                .map(c -> new CustomerDTO(c.getId(), c.getCustomerCode(), c.getFullName(), c.getPhone(), c.getPoints(), c.getCustomerType().getDisplayName()))
                .collect(Collectors.toList());
    }

    /**
     * Thêm một khách hàng mới vào hệ thống.
     */
    public void addCustomer(CustomerDTO dto) {
        Customer c = new Customer();
        c.setCustomerCode(dto.getCustomerCode());
        c.setFullName(dto.getFullName());
        c.setPhone(dto.getPhone());
        customerService.registerCustomer(c);
    }
    
    /**
     * Lấy thông tin chi tiết khách hàng theo SĐT.
     */
    public Customer getCustomerByPhone(String phone) {
        return customerService.getCustomerByPhone(phone);
    }

    /**
     * Đồng bộ và tính toán lại hạng (Rank) cho khách hàng.
     */
    public void syncRanks() {
        customerService.recalculateAllRanks();
    }

    /**
     * Xóa khách hàng dựa trên mã khách hàng.
     */
    public void deleteCustomer(String code) {
        customerService.deactivateCustomer(code);
    }
}