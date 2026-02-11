package com.paymentservice.services;

public interface PaymentService {

    public String CreatePaymentLink(Long orderId);

    public boolean deactivatePaymentLink(String paymentLinkId);
}
