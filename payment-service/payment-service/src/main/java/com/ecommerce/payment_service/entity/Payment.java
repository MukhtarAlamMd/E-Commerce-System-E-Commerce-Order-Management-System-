package com.ecommerce.payment_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Order reference
    @Column(nullable = false)
    private Long orderId;

    // Unique payment reference
    @Column(unique = true, nullable = false)
    private String paymentId;

    // Amount details
    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String currency;

    // Payment info
    private String paymentMethod;   // CARD, UPI, WALLET
    private String status;          // CREATED, VERIFIED, SUCCESS, FAILED, REFUNDED

    // Gateway tracking (Razorpay/Stripe)
    private String gatewayPaymentId;

    // Refund tracking
    private String refundId;

    // Audit fields
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Auto timestamp handling
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
