package com.codewithkarl.store;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
public class OrderService {
    private PaymentService paymentService;
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order Service created");
    }
    public void placeOrder(){
        paymentService.processPayment(10);
    }

    @PostConstruct
    public void init(){
        System.out.println("Order Service PostConstruct");
    }

    @PreDestroy
    public void cleanUp(){
        System.out.println("Order Service CleanUp");
    }
}
