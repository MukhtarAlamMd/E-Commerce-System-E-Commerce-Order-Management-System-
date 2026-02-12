package com.ecommerce.payment_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefundResponse {

    private String refundId;
    private String status;
    private String message;
}
