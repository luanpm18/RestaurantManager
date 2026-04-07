package com.restaurant.service.impl;
import com.restaurant.dao.CustomerDAO;
import com.restaurant.dao.impl.CustomerDAOImpl;
import com.restaurant.model.entity.Customer;
import com.restaurant.model.enumtype.CustomerType;
import com.restaurant.service.CustomerService;
import java.util.List;

/**
 * Triển khai các nghiệp vụ cho Khách hàng.
 * Xử lý logic đăng ký, tích điểm và phân hạng thành viên.
 */
public class CustomerServiceImpl implements CustomerService {
    private CustomerDAO customerDAO = new CustomerDAOImpl();

    /** Đăng ký khách hàng mới */
    @Override
    public void registerCustomer(Customer customer) {
        customerDAO.save(customer);
    }
    /** Lấy thông tin khách hàng theo mã */
    @Override
    public Customer getCustomerByCode(String code) {
        return customerDAO.findByCode(code);
    }
    /** Lấy danh sách toàn bộ khách hàng */
    @Override
    public List<Customer> getAllCustomers() {
        return customerDAO.findAll();
    }

    /**
     * Tra cứu nhanh khách hàng theo SĐT để tính chiết khấu.
     */
    @Override
    public Customer getCustomerByPhone(String phone) {
        return customerDAO.findByPhone(phone);
    }

    /** 
     * Lấy khách hàng theo số điện thoại. 
     * Nếu không tìm thấy, hệ thống tự động tạo khách hàng mới với tên mặc định.
     */
    @Override
    public Customer getOrCreateCustomer(String phone, String name) {
        Customer customer = customerDAO.findByPhone(phone);
        if (customer == null) {
            customer = new Customer();
            customer.setCustomerCode("CUST-" + System.currentTimeMillis());
            customer.setPhone(phone);
            customer.setFullName(name);
            customer.setPoints(0);
            customer.setCustomerType(CustomerType.NEW);
            customerDAO.save(customer);
        }
        return customer;
    }

    /**
     * Cập nhật điểm tích lũy dựa trên giá trị hóa đơn.
     * Tỉ lệ: 10,000 VNĐ = 1 điểm.
     * Tự động nâng hạng: 100 điểm lên Thân thiết, 500 điểm lên VIP.
     */
    @Override
    public void updatePointsAndRank(Long customerId, Double orderAmount) {
        Customer customer = customerDAO.findById(customerId);
        if (customer != null) {
            // Đảm bảo điểm không null bằng cách dùng getter đã có xử lý null
            int currentPoints = customer.getPoints(); 
            
            // Cộng điểm: 1 điểm cho mỗi 10,000 VNĐ
            int newPoints = (int) (orderAmount / 10000);
            customer.setPoints(currentPoints + newPoints);
            
            // Cập nhật hạng dựa trên tổng điểm mới
            int totalPoints = customer.getPoints();
            if (totalPoints >= 500) {
                customer.setCustomerType(CustomerType.VIP);
            } else if (totalPoints >= 100) {
                customer.setCustomerType(CustomerType.REGULAR);
            } else {
                customer.setCustomerType(CustomerType.NEW);
            }
            
            customerDAO.update(customer);
        }
    }

    /**
     * Đồng bộ lại toàn bộ hạng thành viên của khách hàng dựa trên điểm hiện có.
     */
    @Override
    public void recalculateAllRanks() {
        List<Customer> customers = customerDAO.findAll();
        for (Customer customer : customers) {
            int totalPoints = customer.getPoints();
            CustomerType newType;
            if (totalPoints >= 500) {
                newType = CustomerType.VIP;
            } else if (totalPoints >= 100) {
                newType = CustomerType.REGULAR;
            } else {
                newType = CustomerType.NEW;
            }
            
            if (customer.getCustomerType() != newType) {
                customer.setCustomerType(newType);
                customerDAO.update(customer);
            }
        }
    }

    /**
     * Vô hiệu hóa khách hàng (xóa mềm).
     */
    @Override
    public void deactivateCustomer(String code) {
        Customer customer = customerDAO.findByCode(code);
        if (customer != null) {
            customer.setActive(false);
            customerDAO.update(customer);
        }
    }
}