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

import java.time.LocalDateTime;

@Service
public class ShippingInfoServiceImpl implements ShippingInfoService {

    @Autowired
    private ShippingInfoRepository shippingInfoRepository;
    @Autowired
    private OrderFeignClient orderFeignClient;

    @Override
    public ShippingResponseDto shipOrder(ShippingRequestDto request) {
        OrderResponseDto orderResponseDto = validateOrder(request.getOrderId());
        if (orderResponseDto == null) {
            throw new ResourceNotFoundException("Order not found");
        }
        ShippingInfo shippingInfo = new ShippingInfo();
        BeanUtils.copyProperties(request, shippingInfo);
        shippingInfo.setStatus("SHIPPED");
        shippingInfo.setShippedAt(LocalDateTime.now());
        ShippingInfo dbShippingInfo = shippingInfoRepository.save(shippingInfo);

        //TODO: update the order status SHIPPED
        orderFeignClient.updateOrderStatus(request.getOrderId(), shippingInfo.getStatus());

        return mapToShippingInfoResponse(dbShippingInfo);
    }

    private ShippingResponseDto mapToShippingInfoResponse(ShippingInfo dbShippingInfo) {
        ShippingResponseDto response = new ShippingResponseDto();
        BeanUtils.copyProperties(dbShippingInfo, response);
        response.setShippedAt(dbShippingInfo.getShippedAt());
        return response;
    }

    private OrderResponseDto validateOrder(Long orderId) {
        return orderFeignClient.getOrder(orderId);
    }

    @Override
    public void updateShippingStatus(Long orderId, String status) {
        ShippingInfo shippingInfo = shippingInfoRepository.findByOrderId(orderId);
        if (shippingInfo == null) {
            throw new ResourceNotFoundException("Order not found");
        }
        shippingInfo.setStatus(status);
        shippingInfo.setDeliveryDate("DELIVERED".equalsIgnoreCase(status) ? LocalDateTime.now() : null);
        shippingInfoRepository.save(shippingInfo);

        if ("DELIVERED".equalsIgnoreCase(status)){
            // update the order status SHIPPED to DELIVERED
            orderFeignClient.updateOrderStatus(orderId, status);
        }
    }

    @Override
    public ShippingResponseDto getShipping(Long shippingId) {
        ShippingInfo shippingInfo = shippingInfoRepository.findById(shippingId).orElseThrow(
                () -> new ResourceNotFoundException("Shipping Info not found in DB"));
        return mapToShippingInfoResponse(shippingInfo);
    }
}
