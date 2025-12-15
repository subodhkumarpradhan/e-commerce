package com.javaexpress.service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.ProductFeignClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductIntegrationService {

    @Autowired
    private ProductFeignClient productFeignClient;

    @CircuitBreaker(name = "productServiceCB", fallbackMethod = "productFallBack")
    public boolean checkProductExist(Long productId) {
        // TODO: product services api need to call to fetch product information
        boolean productExits = productFeignClient.isProductExits(productId);
        if (!productExits) {
            throw new ResourceNotFoundException("Product does not exist in DB");
        }
        return true;
    }

    private boolean productFallBack(Long productId, Throwable t) {
        log.error("Product Service FallBack {} ", t.getMessage());
        throw new RuntimeException("Product service is unavailable. Please try again later.");
    }
}
