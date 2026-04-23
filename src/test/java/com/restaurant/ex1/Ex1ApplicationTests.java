package com.restaurant.ex1;

import com.restaurant.ex1.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Ex1ApplicationTests {

    @Autowired
    private PaymentService paymentService;

    @Test
    void testPaymentRollback() {
        paymentService.processPayment(1L, 1L, 200.0);
    }
}