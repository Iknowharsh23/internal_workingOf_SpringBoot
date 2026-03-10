package com.AnotherProject.InternalWorkingOfSpringboot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "Stripe")
public class StripePaymentService implements PaymentService{
    @Override
    public String pay() {
        String payment = "Stripe Payment";
        System.out.println("Paying from..." + payment);
        return payment;
    }
}
