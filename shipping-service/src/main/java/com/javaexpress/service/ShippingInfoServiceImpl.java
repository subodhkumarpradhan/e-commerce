package com.javaexpress.service;

import com.javaexpress.dto.OrderResponseDto;
import com.javaexpress.dto.ShippingRequestDto;
import com.javaexpress.dto.ShippingResponseDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.OrderFeignClient;
import com.javaexpress.models.ShippingInfo;
import com.javaexpress.repository.ShippingInfoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShippingInfoServiceImpl implements ShippingInfoService {

    @Autowired
    private ShippingInfoRepository shippingInfoRepository;
    @Autowired
    private OrderFeignClient orderFeignClient;

    @Override
    public ShippingResponseDto addShipping(ShippingRequestDto request) {
        OrderResponseDto orderResponseDto = validateOrder(request.getOrderId());
        if (orderResponseDto == null) {
            throw new ResourceNotFoundException("Order not found");
        }
        ShippingInfo shippingInfo = new ShippingInfo();
        BeanUtils.copyProperties(request, shippingInfo);
        ShippingInfo dbShippingInfo = shippingInfoRepository.save(shippingInfo);
        return mapToShippingInfoResponse(dbShippingInfo);
    }

    private ShippingResponseDto mapToShippingInfoResponse(ShippingInfo dbShippingInfo) {
        ShippingResponseDto response = new ShippingResponseDto();
        BeanUtils.copyProperties(dbShippingInfo, response);
        return response;
    }

    private OrderResponseDto validateOrder(Long orderId) {
        return orderFeignClient.getOrder(orderId);
    }

    @Override
    public ShippingResponseDto updateShippingStatus(ShippingRequestDto request, Long shippingId) {
        OrderResponseDto orderResponseDto = validateOrder(request.getOrderId());
        if (orderResponseDto == null) {
            throw new ResourceNotFoundException("Order not found");
        }
        ShippingInfo shippingInfo = shippingInfoRepository.findById(shippingId).orElseThrow(
                ()->new ResourceNotFoundException("Shipping Info not found in DB"));
        shippingInfo.setStatus(request.getStatus());
        shippingInfo.setDeliveryDate(request.getDeliveryDate());
        ShippingInfo dbShippingInfo = shippingInfoRepository.save(shippingInfo);
        return mapToShippingInfoResponse(dbShippingInfo);
    }

    @Override
    public ShippingResponseDto getShipping(Long shippingId) {
        ShippingInfo shippingInfo = shippingInfoRepository.findById(shippingId).orElseThrow(
                ()->new ResourceNotFoundException("Shipping Info not found in DB"));
        return mapToShippingInfoResponse(shippingInfo);
    }
}
