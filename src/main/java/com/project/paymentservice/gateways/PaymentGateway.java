package com.project.paymentservice.gateways;

import com.project.paymentservice.models.Payment;

// What the service needs from any payment provider. Spring chooses the provider that implements this.
public interface PaymentGateway {

    // The two things we need from the provider's answer: its id for the link, and the address the customer opens.
    record Link(String id, String shortUrl) {
    }

    Link createLink(Payment payment);
}
