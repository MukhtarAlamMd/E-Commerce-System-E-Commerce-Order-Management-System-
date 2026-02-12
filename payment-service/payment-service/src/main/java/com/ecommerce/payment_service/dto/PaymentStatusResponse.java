package com.ecommerce.payment_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentStatusResponse {

    private String paymentId;
    private String status;
}
