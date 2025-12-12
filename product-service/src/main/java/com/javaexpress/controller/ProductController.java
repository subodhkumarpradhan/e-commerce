package com.javaexpress.controller;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ProductResponseDto addProduct(@RequestBody ProductRequestDto requestDto){
        return productService.addProduct(requestDto);
    }

    @GetMapping("/{productId}")
    public ProductResponseDto getProduct(@PathVariable Long productId){
        return productService.getProductById(productId);
    }

    @GetMapping("exits/{productId}")
    public boolean isProductExits(@PathVariable Long productId){
        return productService.isProductExits(productId);
    }
}
