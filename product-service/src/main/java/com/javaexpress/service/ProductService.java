package com.javaexpress.service;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;

public interface ProductService {
    boolean isProductExits(Long productId);
    ProductResponseDto addProduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(Long productId);
}
