package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ShippingRequestDto {

    private Long orderId;
    private String shippingMethod; // STANDARD, NEXT-DAY
    private LocalDateTime shippedAt;
    private LocalDateTime deliveryDate;
    private String status; // SHIPPED, IN_TRANSIT, DELIVERED
    private String carrier; // FedEx, Shadown, DHL, UPS
}
