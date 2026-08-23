package org.example.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentServiceTest {

    private final PaymentService paymentService = new PaymentService();

    @Test
    void successfulPayment_returnsSuccessResult() {
        PaymentResult result = paymentService.processPayment("4111111111111111", 100.00);

        assertTrue(result.isSuccess());
    }

    @Test
    void invalidAmount_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.processPayment("4111111111111111", -10.00)
        );

        assertEquals("Amount must be greater than zero", exception.getMessage());
    }

    @Test
    void declinedCard_returnsFailureResult() {
        PaymentResult result = paymentService.processPayment(PaymentService.DECLINED_TEST_CARD, 50.00);

        assertFalse(result.isSuccess());
        assertEquals("Payment declined by issuer", result.getMessage());
    }
}
