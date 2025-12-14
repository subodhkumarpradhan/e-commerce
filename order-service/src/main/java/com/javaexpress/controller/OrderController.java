package com.javaexpress.controller;

import com.javaexpress.dto.OrderResponseDto;
import com.javaexpress.dto.PlacedOrderRequestDto;
import com.javaexpress.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public OrderResponseDto placeOrder(@RequestBody PlacedOrderRequestDto request){
        log.info("OrderController:: placeOrder {}", request.getUserId());
        return orderService.placeOrder(request);
    }

    @GetMapping("/{userId}")
    public List<OrderResponseDto> getOrderByUser(@PathVariable Long userId){
        log.info("OrderController:: get Order By UserId {}", userId);
        return orderService.getOrderByUser(userId);
    }

    @PutMapping("/{orderId}/{status}")
    public OrderResponseDto updateOrderStatus(@PathVariable Long orderId, @PathVariable String status){
        log.info("OrderController:: change the order status as {} by Order Id {} ", status, orderId);
        return orderService.updateOrderStatus(orderId, status);
    }

    @GetMapping("/order/{orderId}")
    public OrderResponseDto getOrder(@PathVariable Long orderId){
        log.info("OrderController:: get order by orderId {} ", orderId);
        return orderService.findById(orderId);
    }
}
