package com.paymentservice.paymentgateways;

import org.springframework.stereotype.Component;

@Component
public class RazorPayPaymentGateWay implements PaymentGateWay{
    @Override
    public String CreatePaymentLink(Long orderId) {
        return "";
    }

    @Override
    public boolean DeactivatePaymentLink(String paymentLinkId) {
        return false;
    }
}
