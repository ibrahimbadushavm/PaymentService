package com.paymentservice.services;

import com.paymentservice.paymentgateways.PaymentGateWay;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    private PaymentGateWay paymentGateWay;

    public PaymentServiceImpl(PaymentGateWay paymentGateWay) {
        this.paymentGateWay = paymentGateWay;
    }

    @Override
    public String CreatePaymentLink(Long orderId) {
        return paymentGateWay.CreatePaymentLink(orderId);
    }

    @Override
    public boolean deactivatePaymentLink(String paymentLinkId) {
        return paymentGateWay.DeactivatePaymentLink(paymentLinkId);
    }
}
