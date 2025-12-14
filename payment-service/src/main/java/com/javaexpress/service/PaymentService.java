package com.javaexpress.service;

import com.javaexpress.dto.PaymentRequestDto;
import com.javaexpress.dto.PaymentResponseDto;

public interface PaymentService {
    PaymentResponseDto processPayment(PaymentRequestDto request);
}
