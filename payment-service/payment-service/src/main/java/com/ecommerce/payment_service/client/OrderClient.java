package com.ecommerce.payment_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderClient {

    @PutMapping("/orders/{orderId}/status/PAID")
    void updateOrderStatus(@PathVariable Long orderId);

}
