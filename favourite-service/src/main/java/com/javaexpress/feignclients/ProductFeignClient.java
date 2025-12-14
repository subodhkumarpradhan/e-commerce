package com.javaexpress.feignclients;

import com.javaexpress.dto.ProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE", path = "/products")
public interface ProductFeignClient {

    @GetMapping("/{productId}")
    public ProductResponseDto getProduct(@PathVariable Long productId);
}
