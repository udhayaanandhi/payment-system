package com.payment;

public class PaymentProcessor {
    public boolean processPayment(double amount, String cardNumber) {
        // Validation: Amount must be positive and card must be 16 digits
        if (amount <= 0) {
            return false;
        }
        if (cardNumber == null || cardNumber.length() != 16) {
            return false;
        }
        // Simulation: Logic for secure transaction
        return true;
    }
}
