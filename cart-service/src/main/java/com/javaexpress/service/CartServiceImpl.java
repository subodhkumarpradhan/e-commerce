package com.javaexpress.service;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.CartItemResponseDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.models.CartItem;
import com.javaexpress.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private ProductIntegrationService productIntegrationService;
    @Autowired
    private UserIntegrationService userIntegrationService;

    @Override
    public CartItemResponseDto addToCart(CartItemRequestDto request) {
        boolean productExits = productIntegrationService.checkProductExist(request.getProductId());
        UserDto userDto = userIntegrationService.fetchUser(request);

        CartItem cartItem = new CartItem();
        BeanUtils.copyProperties(request, cartItem);
        CartItem dbCartItem = cartItemRepository.save(cartItem);
        return matToResponseDto(dbCartItem);
    }

    private CartItemResponseDto matToResponseDto(CartItem dbCartItem) {
        CartItemResponseDto responseDto = new CartItemResponseDto();
        BeanUtils.copyProperties(dbCartItem, responseDto);
        ;
        return responseDto;
    }

    @Override
    public List<CartItemResponseDto> getUserCart(Long userId) {
        return cartItemRepository.findByUserId(userId).stream()
                .map(this::matToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void removeItem(Long userId, Long productId) {
        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
    }

    @Override
    public CartItemResponseDto updateQuantity(CartItemRequestDto request) {
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .orElseThrow(() -> new RuntimeException("Item not found in the cart"));
        cartItem.setQuantity(request.getQuantity());
        CartItem dbCart = cartItemRepository.save(cartItem);
        return matToResponseDto(dbCart);
    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
