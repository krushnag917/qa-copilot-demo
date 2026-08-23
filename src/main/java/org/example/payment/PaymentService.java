package org.example.payment;

/**
 * A minimal payment processor used for demo/testing purposes.
 */
public class PaymentService {

    /**
     * A card number that always simulates a declined payment.
     * Used so payment failures can be tested deterministically.
     */
    public static final String DECLINED_TEST_CARD = "0000000000000000";

    public PaymentResult processPayment(String cardNumber, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (DECLINED_TEST_CARD.equals(cardNumber)) {
            return PaymentResult.failure("Payment declined by issuer");
        }

        return PaymentResult.success("Payment of " + amount + " processed successfully");
    }
}
