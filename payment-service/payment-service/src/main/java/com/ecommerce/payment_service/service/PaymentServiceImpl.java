package com.ecommerce.payment_service.service;

import com.ecommerce.payment_service.dto.*;
import com.ecommerce.payment_service.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {

        String paymentId = UUID.randomUUID().toString();

        return PaymentResponse.builder()
                .paymentId(paymentId)
                .status("CREATED")
                .message("Payment initiated successfully")
                .build();
    }

    @Override
    public PaymentStatusResponse verifyPayment(String paymentId) {

        return PaymentStatusResponse.builder()
                .paymentId(paymentId)
                .status("VERIFIED")
                .build();
    }

    @Override
    public PaymentResponse confirmPayment(String paymentId) {

        return PaymentResponse.builder()
                .paymentId(paymentId)
                .status("SUCCESS")
                .message("Payment confirmed")
                .build();
    }

    @Override
    public RefundResponse refundPayment(String paymentId) {

        return RefundResponse.builder()
                .refundId(UUID.randomUUID().toString())
                .status("REFUNDED")
                .message("Refund processed successfully")
                .build();
    }

    @Override
    public PaymentStatusResponse getPaymentStatus(String paymentId) {

        return PaymentStatusResponse.builder()
                .paymentId(paymentId)
                .status("SUCCESS")
                .build();
    }
}
