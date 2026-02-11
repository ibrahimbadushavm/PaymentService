package com.paymentservice.paymentgateways;

public interface PaymentGateWay {

    public String CreatePaymentLink(Long orderId);

    public boolean DeactivatePaymentLink(String paymentLinkId);
}
