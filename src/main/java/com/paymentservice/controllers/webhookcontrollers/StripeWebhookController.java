package com.paymentservice.controllers.webhookcontrollers;

import com.paymentservice.services.PaymentService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/webhooks/stripe")
public class StripeWebhookController {

    @Value("${stripe.signing.secret}")
    private String stripe_signing_secret;

    private final PaymentService paymentService;

    public StripeWebhookController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping()
    public ResponseEntity<String> handleWebhook(
            HttpServletRequest request,
            @RequestHeader(value = "Stripe-Signature", required = false) String sigHeader)
            throws IOException {

        String payload = new String(request.getInputStream().readAllBytes());

        try {
            Event event = Webhook.constructEvent(payload, sigHeader, stripe_signing_secret);  // Verify signature

            if ("checkout.session.completed".equals(event.getType())) {
                Session session = (Session) event.getData().getObject();
                String paymentLinkId = session.getPaymentLink();
                paymentService.deactivatePaymentLink(paymentLinkId);
            }
            return ResponseEntity.ok("deactivated");
        } catch (SignatureVerificationException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
