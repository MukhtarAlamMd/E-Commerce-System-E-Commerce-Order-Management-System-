package com.ecommerce.payment_service.dto;

import lombok.Data;

@Data
public class PaymentRequest {

    private Long orderId;
    private Double amount;
    private String currency;
    private String paymentMethod; // CARD, UPI, WALLET
}
