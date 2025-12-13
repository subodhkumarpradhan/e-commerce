package com.javaexpress.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE", path = "/products")
public interface ProductFeignClient {

    @GetMapping("exits/{productId}")
    public boolean isProductExits(@PathVariable Long productId);
}
