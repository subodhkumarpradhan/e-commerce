package com.javaexpress.service;

import com.javaexpress.dto.ShippingRequestDto;
import com.javaexpress.dto.ShippingResponseDto;

public interface ShippingInfoService {
    ShippingResponseDto addShipping(ShippingRequestDto request);
    ShippingResponseDto updateShippingStatus(ShippingRequestDto request, Long shippingId);
    ShippingResponseDto getShipping(Long shippingId);
}
