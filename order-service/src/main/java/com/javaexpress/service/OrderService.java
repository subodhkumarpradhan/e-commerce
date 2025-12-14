package com.javaexpress.service;

import com.javaexpress.dto.OrderResponseDto;
import com.javaexpress.dto.PlacedOrderRequestDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto placeOrder(PlacedOrderRequestDto request);
    List<OrderResponseDto> getOrderByUser(Long userId);
    OrderResponseDto updateOrderStatus(Long orderId, String status);
    OrderResponseDto findById(Long orderId);
}
