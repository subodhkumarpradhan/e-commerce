package com.javaexpress.service;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.exception.ResourceFoundException;
import com.javaexpress.models.Product;
import com.javaexpress.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public boolean isProductExits(Long productId) {
        return productRepository.existsById(productId);
    }

    @Override
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
        Product product = new Product();
        BeanUtils.copyProperties(productRequestDto, product);
        Product dbProduct = productRepository.save(product);
        return mapToDto(dbProduct);
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        return productRepository.findById(productId).map(p -> mapToDto(p))
                .orElseThrow(() -> new ResourceFoundException("Product not found in DB"));
    }

    public ProductResponseDto mapToDto(Product product) {
        ProductResponseDto response = new ProductResponseDto();
        BeanUtils.copyProperties(product, response);
        return response;
    }
}
