package com.project.paymentservice.gateways;

import com.project.paymentservice.models.Payment;

// What the service needs from any payment provider. Spring chooses the provider that implements this.
public interface PaymentGateway {

    String name();

    GatewayLink createLink(Payment payment);

    GatewayState fetchState(Payment payment);
}
