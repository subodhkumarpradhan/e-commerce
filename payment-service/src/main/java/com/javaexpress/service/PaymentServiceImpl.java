package com.javaexpress.service;

import com.javaexpress.dto.OrderResponseDto;
import com.javaexpress.dto.PaymentRequestDto;
import com.javaexpress.dto.PaymentResponseDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.OrderFeignClient;
import com.javaexpress.feignclients.UserFeignClient;
import com.javaexpress.models.Payment;
import com.javaexpress.repository.PaymentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private OrderFeignClient orderFeignClient;
    @Autowired
    UserIntegrationService userIntegrationService; // Inject new Service

    @Override
    public PaymentResponseDto processPayment(PaymentRequestDto request) {
        UserDto userDto = userIntegrationService.fetchUser(request); // will trigger circuit breaker
        OrderResponseDto orderResponseDto = validateOrder(request.getOrderId());
        if (orderResponseDto == null) {
            throw new ResourceNotFoundException("Order not found in DB");
        }
        Payment payment = new Payment();
        BeanUtils.copyProperties(request, payment);
        payment.setStatus("COMPLETED");
        Payment dbPayment = paymentRepository.save(payment);
        return mapToPaymentResponse(dbPayment, userDto);
    }

    private PaymentResponseDto mapToPaymentResponse(Payment dbPayment, UserDto userDto) {
        PaymentResponseDto response = new PaymentResponseDto();
        BeanUtils.copyProperties(dbPayment, response);
        response.setUserDto(userDto);
        return response;
    }

    private OrderResponseDto validateOrder(Long orderId) {
        return orderFeignClient.getOrder(orderId);
    }
}
