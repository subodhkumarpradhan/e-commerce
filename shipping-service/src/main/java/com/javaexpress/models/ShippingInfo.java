package com.javaexpress.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "shipping_info")
@Getter
@Setter
public class ShippingInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long orderId;
    private String shippingMethod; // STANDARD, NEXT-DAY
    private LocalDateTime shippedAt;
    private LocalDateTime deliveryDate;
    private String status; // SHIPPED, IN_TRANSIT, DELIVERED
    private String carrier; // FedEx, Shadown, DHL, UPS
}
