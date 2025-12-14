package com.javaexpress.feignclients;

import com.javaexpress.dto.CartItemResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@FeignClient(name = "CART-SERVICE", path = "/cart")
public interface CartFeignClient {

    @GetMapping("/{userId}")
    public List<CartItemResponseDto> getCartByUserId(@PathVariable Long userId);

    @DeleteMapping("/clear/{userId}")
    public void clearUserCart(@PathVariable Long userId);
}
