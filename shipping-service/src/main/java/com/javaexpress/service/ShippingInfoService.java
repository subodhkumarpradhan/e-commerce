package com.javaexpress.service;

import com.javaexpress.dto.ShippingRequestDto;
import com.javaexpress.dto.ShippingResponseDto;

public interface ShippingInfoService {
    ShippingResponseDto shipOrder(ShippingRequestDto request);
    void updateShippingStatus(Long orderId, String status);
    ShippingResponseDto getShipping(Long shippingId);
}
