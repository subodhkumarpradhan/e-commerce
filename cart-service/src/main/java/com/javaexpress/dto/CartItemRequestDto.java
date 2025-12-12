package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemRequestDto {
    private Long userId;
    private Long productId;
    private Integer quantity;
}
