package com.javaexpress.controller;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.CartItemResponseDto;
import com.javaexpress.service.CartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@Slf4j
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping
    public CartItemResponseDto addItemToCart(@RequestBody CartItemRequestDto request){
        log.info("CartController:: create Cart {} ", request);
        return cartService.addToCart(request);
    }

    @PutMapping
    public CartItemResponseDto updateQuantity(@RequestBody CartItemRequestDto request){
        log.info("CartController:: update Cart {} ", request);
        return cartService.updateQuantity(request);
    }

    @GetMapping("/{userId}")
    public List<CartItemResponseDto> getCartByUserId(@PathVariable Long userId){
        return cartService.getUserCart(userId);
    }

    @DeleteMapping("/clear/{userId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void clearUserCart(@PathVariable Long userId){
        cartService.clearCart(userId);
    }

    // combination of path variable and request param
    @DeleteMapping("/remove/{productId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void removeItemFromCart(@PathVariable Long productId, @RequestParam Long userId){
        cartService.removeItem(userId, productId);
    }
}
