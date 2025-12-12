package com.javaexpress.service;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.CartItemResponseDto;
import com.javaexpress.models.CartItem;

import java.util.List;

public interface CartService {
    CartItemResponseDto addToCart(CartItemRequestDto request);
    List<CartItemResponseDto> getUserCart(Long userId);
    void removeItem(Long userId, Long productId);
    CartItemResponseDto updateQuantity(CartItemRequestDto request);
    void clearCart(Long userId);
}
