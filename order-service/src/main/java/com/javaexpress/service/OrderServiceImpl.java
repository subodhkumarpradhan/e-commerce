package com.javaexpress.service;

import com.javaexpress.dto.*;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.CartFeignClient;
import com.javaexpress.feignclients.ProductFeignClient;
import com.javaexpress.feignclients.UserFeignClient;
import com.javaexpress.models.Order;
import com.javaexpress.models.OrderItem;
import com.javaexpress.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrderRepository orderRepository;
    private UserFeignClient userFeignClient;
    private ProductFeignClient productFeignClient;
    private CartFeignClient cartFeignClient;

    @Override
    public OrderResponseDto placeOrder(PlacedOrderRequestDto request) {
        UserDto userDto = validateUser(request.getUserId());
        if (userDto == null) {
            throw new ResourceNotFoundException("User not found in DB");
        }
        List<CartItemResponseDto> cartItems = fetchCartItems(request.getUserId());
        if (cartItems == null && cartItems.isEmpty()) {
            throw new ResourceNotFoundException("Items is Empty");
        }
        BigDecimal totalPrice = calculateTotalPrice(cartItems);
        List<OrderItem> orderItems = buildOrderItems(cartItems);

        Order order = createOrder(request, totalPrice, orderItems);
        Order dbOrder = orderRepository.save(order);
        cartFeignClient.clearUserCart(request.getUserId());
        return mapToOrderResponse(dbOrder, userDto);
    }

    @Override
    public List<OrderResponseDto> getOrderByUser(Long userId) {
        UserDto userDto = validateUser(userId);
        if (userDto==null){
            throw new ResourceNotFoundException("User not found in DB");
        }
        List<Order> orders = orderRepository.findByuserId(userId);
        if (orders==null && orders.isEmpty()){
            throw new ResourceNotFoundException("Order not found");
        }
        List<OrderResponseDto> dtos = new ArrayList<>();
        for (Order order: orders){
            dtos.add(mapToOrderResponse(order, userDto));
        }
        return dtos;
    }

    @Override
    public OrderResponseDto updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElseThrow(
                ()->new ResourceNotFoundException("Order now found by ID: " + orderId));
        order.setStatus(status);
        Order dbOrder = orderRepository.save(order);
        UserDto userDto = validateUser(dbOrder.getUserId());
        return mapToOrderResponse(dbOrder, userDto);
    }

    @Override
    public OrderResponseDto findById(Long orderId) {
        Order dbOrder = orderRepository.findById(orderId).orElseThrow(
                ()->new ResourceNotFoundException("Order not found in DB"));
        UserDto userDto = validateUser(dbOrder.getUserId());
        return mapToOrderResponse(dbOrder, userDto);
    }

    private OrderResponseDto mapToOrderResponse(Order dbOrder, UserDto userDto) {
        OrderResponseDto dto = new OrderResponseDto();
        BeanUtils.copyProperties(dbOrder, dto, "items");  // Exclude items to map manually
        dto.setOrderId(dbOrder.getId());
        dto.setUserDto(userDto);

        List<OrderItemResponseDto> orderItemsResponse = dbOrder.getItems().stream().map(item -> {
            OrderItemResponseDto itemDto = new OrderItemResponseDto();
            BeanUtils.copyProperties(item, itemDto);
            return itemDto;
        }).collect(Collectors.toList());
        dto.setItems(orderItemsResponse);
        return dto;
    }

    private static Order createOrder(PlacedOrderRequestDto request, BigDecimal totalPrice, List<OrderItem> orderItems) {
        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setTotalPrice(totalPrice);
        order.setStatus("PLACED");

        for (OrderItem item : orderItems) {
            item.setOrder(order);
        }
        order.setItems(orderItems);
        return order;
    }

    private List<OrderItem> buildOrderItems(List<CartItemResponseDto> cartItems) {
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItemResponseDto item : cartItems) {
            ProductResponseDto product = productFeignClient.getProduct(item.getProductId());
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(item.getProductId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(product.getPrice());
            orderItems.add(orderItem);
        }
        return orderItems;
    }

    private BigDecimal calculateTotalPrice(List<CartItemResponseDto> cartItems) {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItemResponseDto item : cartItems) {
            ProductResponseDto product = productFeignClient.getProduct(item.getProductId());
            Integer quantity = item.getQuantity();
            BigDecimal individualPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));
            total = total.add(individualPrice);
        }
        return total;
    }

    private List<CartItemResponseDto> fetchCartItems(Long userId) {
        return cartFeignClient.getCartByUserId(userId);
    }

    private UserDto validateUser(Long userId) {
        return userFeignClient.fetchUser(userId.intValue());
    }

}
