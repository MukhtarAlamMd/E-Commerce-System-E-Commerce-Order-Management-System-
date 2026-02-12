package com.ecommerce.payment_service.controller;

import com.ecommerce.payment_service.dto.*;
import com.ecommerce.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // Create Payment
    @PostMapping("/create")
    public PaymentResponse create(@RequestBody PaymentRequest request) {
        return paymentService.createPayment(request);
    }

    // Verify Payment
    @GetMapping("/verify/{paymentId}")
    public PaymentStatusResponse verify(@PathVariable String paymentId) {
        return paymentService.verifyPayment(paymentId);
    }

    // Confirm Payment
    @PostMapping("/confirm/{paymentId}")
    public PaymentResponse confirm(@PathVariable String paymentId) {
        return paymentService.confirmPayment(paymentId);
    }

    // Refund Payment
    @PostMapping("/refund/{paymentId}")
    public RefundResponse refund(@PathVariable String paymentId) {
        return paymentService.refundPayment(paymentId);
    }

    // Get Payment Status
    @GetMapping("/status/{paymentId}")
    public PaymentStatusResponse status(@PathVariable String paymentId) {
        return paymentService.getPaymentStatus(paymentId);
    }
}
