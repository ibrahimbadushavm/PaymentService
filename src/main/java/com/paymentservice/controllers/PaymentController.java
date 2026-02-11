package com.paymentservice.controllers;

import com.paymentservice.models.MakePaymentReqDto;
import com.paymentservice.services.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public String makePayment(@RequestBody MakePaymentReqDto makePaymentReqDto) {
        return paymentService.CreatePaymentLink(makePaymentReqDto.getOrderId());
    }
}
