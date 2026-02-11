package com.paymentservice.paymentgateways;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.model.Product;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PaymentLinkUpdateParams;
import com.stripe.param.PriceCreateParams;
import com.stripe.param.ProductCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.io.Console;

@Component
@Primary
public class StripePaymentGateWay implements PaymentGateWay {

    @Value("${stripe.secret.key}")
    private String stripe_secret_key;

    @Value("${payment.success.url}")
    private String payment_success_url;

    @Override
    public String CreatePaymentLink(Long orderId) {
        //order is not fetched from order-service as this is just a demo, and we are not using order details to create payment link
        Stripe.apiKey = stripe_secret_key;
        try {
            ProductCreateParams productCreateParams =
                    ProductCreateParams.builder().setName("MacBook").build();
            Product product = Product.create(productCreateParams);


            PriceCreateParams priceCreateParams =
                    PriceCreateParams.builder()
                            .setCurrency("inr")
                            .setUnitAmount(10000L)
                            .setProduct(product.getId())
                            .build();

            Price price = Price.create(priceCreateParams);
            PaymentLinkCreateParams params =
                    PaymentLinkCreateParams.builder()
                            .addLineItem(
                                    PaymentLinkCreateParams.LineItem.builder()
                                            .setPrice(price.getId())
                                            .setQuantity(1L)
                                            .build()
                            )
                            .setAfterCompletion(
                                    PaymentLinkCreateParams.AfterCompletion.builder()
                                            .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                            .setRedirect(
                                                    PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                                            .setUrl(payment_success_url)
                                                            .build()
                                            )
                                            .build()
                            ).build();

            PaymentLink paymentLink = PaymentLink.create(params);
            return paymentLink.getUrl();
        } catch (StripeException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean DeactivatePaymentLink(String paymentLinkId) {
        Stripe.apiKey = stripe_secret_key;
        try {
            // Ensure Stripe key is set
            if (stripe_secret_key != null) {
                PaymentLink link = PaymentLink.retrieve(paymentLinkId);

                if (link != null && Boolean.TRUE.equals(link.getActive())) {
                    PaymentLinkUpdateParams params = PaymentLinkUpdateParams.builder()
                            .setActive(false)
                            .putMetadata("deactivated_reason", "payment_completed")
                            .putMetadata("deactivated_at", String.valueOf(System.currentTimeMillis()))
                            .build();

                    PaymentLink updated = link.update(params);
                } else {
                    System.out.println("Payment link " + paymentLinkId + "already inactive or not found%n");
                }
            }
        } catch (StripeException e) {
            System.out.println("Error deactivating payment link " + paymentLinkId + ": " + e.getMessage());
        }
        return true;
    }
}
