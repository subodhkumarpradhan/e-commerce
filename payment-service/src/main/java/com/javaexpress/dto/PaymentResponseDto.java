package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PaymentResponseDto {

    private Long id;
    private Long orderId;
    private Long userId;
    private BigDecimal amount;
    private String status; // SUCCESS, FAILED, PENDING
    private LocalDateTime paymentTime;
}
