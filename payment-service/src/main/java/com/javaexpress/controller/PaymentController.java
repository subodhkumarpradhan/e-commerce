package com.javaexpress.controller;

import com.javaexpress.dto.PaymentRequestDto;
import com.javaexpress.dto.PaymentResponseDto;
import com.javaexpress.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentResponseDto processPayment(@RequestBody PaymentRequestDto request){
        return paymentService.processPayment(request);
    }
}
