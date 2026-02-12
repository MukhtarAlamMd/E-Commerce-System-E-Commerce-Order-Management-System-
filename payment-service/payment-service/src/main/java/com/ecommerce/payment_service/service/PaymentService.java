package com.ecommerce.payment_service.service;

import com.ecommerce.payment_service.dto.*;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest request);

    PaymentStatusResponse verifyPayment(String paymentId);

    PaymentResponse confirmPayment(String paymentId);

    RefundResponse refundPayment(String paymentId);

    PaymentStatusResponse getPaymentStatus(String paymentId);
}
