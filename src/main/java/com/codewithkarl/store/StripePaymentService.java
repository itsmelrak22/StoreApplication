package com.codewithkarl.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service("stripe")
public class StripePaymentService implements PaymentService {
    @Value("${stripe.apiURL}")
    private String apiURL;

    @Value("${stripe.enabled}")
    private Boolean enabled;

    @Value("${stripe.timeout:3000}")
    private  int timeout;

    @Value("${stripe.supported-currencies}")
    private List<String> supportedCurrencies;

    @Override
    public void processPayment(double amount){
        System.out.println("Payment: Stripe");
        System.out.println("Amount: " + amount);
        System.out.println("apiURL: " + apiURL);
        System.out.println("enabled: " + enabled);
        System.out.println("timeout: " + timeout);
        System.out.println("Currencies: " + supportedCurrencies);


    }
}
