package com.payment;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class PaymentProcessorTest {
    PaymentProcessor processor = new PaymentProcessor();

    @Test
    public void testValidPayment() {
        assertTrue(processor.processPayment(100.0, "1234567890123456"));
    }

    @Test
    public void testInvalidAmount() {
        assertFalse(processor.processPayment(-10.0, "1234567890123456"));
    }

    @Test
    public void testInvalidCardNumber() {
        assertFalse(processor.processPayment(100.0, "12345"));
    }
}
