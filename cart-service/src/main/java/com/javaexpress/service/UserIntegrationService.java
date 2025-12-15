package com.javaexpress.service;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.UserFeignClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserIntegrationService {

    @Autowired
    private UserFeignClient userFeignClient;

    @CircuitBreaker(name = "userServiceCB", fallbackMethod = "userFallBack")
    // TODO: user service api need to call to fetch user details
    public UserDto fetchUser(CartItemRequestDto request) {
        UserDto userDto = validateUser(request.getUserId());
        if (userDto == null) {
            throw new ResourceNotFoundException("User not found in DB");
        }
        return userDto;
    }

    private UserDto userFallBack(CartItemRequestDto request, Throwable t) {
        log.error("User Service FallBack {} ", t.getMessage());
        throw new RuntimeException("User service is unavailable. Please try again later.");
    }

    private UserDto validateUser(Long userId) {
        return userFeignClient.fetchUser(userId.intValue());
    }
}
