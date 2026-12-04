package com.project.paymentservice.dto;

import com.project.paymentservice.models.Payment;

import java.time.Instant;
import java.util.UUID;

// What we send back. We never send the user id or the idempotency key.
public record PaymentResponseDto(UUID id, String orderRef, long amount, String currency, String gateway, String status,
                         String gatewayReference, String paymentUrl, String failureReason,
                         Instant createdAt) {

    public static PaymentResponseDto from(Payment p) {
        return new PaymentResponseDto(p.getId(), p.getOrderRef(), p.getAmount(), p.getCurrency(), p.getGateway(),
                p.getStatus().name(), p.getGatewayReference(), p.getPaymentUrl(), p.getFailureReason(),
                p.getCreatedAt());    }
}
