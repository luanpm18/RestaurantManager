package com.restaurant.controller;

import com.restaurant.model.dto.OrderItemDTO;
import com.restaurant.service.OrderItemService;
import com.restaurant.service.impl.OrderItemServiceImpl;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller quản lý các món ăn trong đơn hàng.
 */
public class OrderItemController {
    private final OrderItemService itemService = new OrderItemServiceImpl();

    /**
     * Lấy danh sách chi tiết các món ăn của một đơn hàng.
     */
    public List<OrderItemDTO> getItemsByOrder(Long orderId) {
        return itemService.getItemsByOrderId(orderId).stream()
                .map(i -> new OrderItemDTO(i.getDish().getDishName(), i.getQuantity(), i.getPriceAtOrder()))
                .collect(Collectors.toList());
    }
}