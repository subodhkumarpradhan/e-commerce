package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PaymentRequestDto {

    private Long orderId;
    private Long userId;
    private BigDecimal amount;
}
