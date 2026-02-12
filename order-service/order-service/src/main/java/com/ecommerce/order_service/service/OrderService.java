package com.ecommerce.order_service.service;

import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.entity.Order;

public interface OrderService {

    Order createOrder(OrderRequest request);

    Order updateOrderStatus(Long orderId, String status);
}
