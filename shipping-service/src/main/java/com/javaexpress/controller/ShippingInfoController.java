package com.javaexpress.controller;

import com.javaexpress.dto.ShippingRequestDto;
import com.javaexpress.dto.ShippingResponseDto;
import com.javaexpress.service.ShippingInfoService;
import jakarta.ws.rs.Path;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipping")
@Slf4j
public class ShippingInfoController {

    @Autowired
    private ShippingInfoService shippingInfoService;

    @PostMapping
    public ShippingResponseDto addShippingInfo(@RequestBody ShippingRequestDto request){
        log.info("ShippingInfoController: addShippingInfo {} ", request);
        return shippingInfoService.addShipping(request);
    }

    @PutMapping("/update/{shippingId}")
    public ShippingResponseDto updateShippingStatus(@RequestBody ShippingRequestDto request, @PathVariable Long shippingId){
        log.info("ShippingInfoController: Update shipping status {} and delivery Date {} by ShippingId {} ",
                request.getStatus(), request.getDeliveryDate(), shippingId);
        return shippingInfoService.updateShippingStatus(request, shippingId);
    }

    @GetMapping("/{shippingId}")
    public ShippingResponseDto getShipping(@PathVariable Long shippingId){
        log.info("ShippingInfoController: get Shipping Details By Id {} ", shippingId);
        return shippingInfoService.getShipping(shippingId);
    }
}
