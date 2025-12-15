package com.javaexpress.feignclients;

import com.javaexpress.dto.OrderResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "ORDER-SERVICE", path = "/orders")
public interface OrderFeignClient {

    @GetMapping("/order/{orderId}")
    public OrderResponseDto getOrder(@PathVariable Long orderId);

    @PutMapping("/{orderId}/{status}")
    public void updateOrderStatus(@PathVariable Long orderId, @PathVariable String status);
}
