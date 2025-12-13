package com.javaexpress.service;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.CartItemResponseDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceFoundException;
import com.javaexpress.feignclients.ProductFeignClient;
import com.javaexpress.feignclients.UserFeignClient;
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
    private ProductFeignClient productFeignClient;
    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public CartItemResponseDto addToCart(CartItemRequestDto request) {
        // TODO: product services api need to call to fetch product information
        boolean productExits = productFeignClient.isProductExits(request.getProductId());
        if (!productExits) {
            throw new ResourceFoundException("Product does not exist in DB");
        }
        // TODO: user service api need to call to fetch user details
        UserDto userDto = userFeignClient.fetchUser(request.getUserId().intValue());
        if (userDto == null) {
            throw new ResourceFoundException("User does not exist in DB");
        }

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
