package com.javaexpress.controller;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ProductResponseDto addProduct(@RequestBody ProductRequestDto requestDto){
        log.info("ProductController:: create product {} ", requestDto);
        return productService.addProduct(requestDto);
    }

    @GetMapping("/{productId}")
    public ProductResponseDto getProduct(@PathVariable Long productId){
        log.info("ProductController:: get product by Id {} ", productId);
        return productService.getProductById(productId);
    }

    @GetMapping("exits/{productId}")
    public boolean isProductExits(@PathVariable Long productId){
        log.info("ProductController:: isProductExits {} ", productId);
        return productService.isProductExits(productId);
    }
}
