package org.example.payment;

/**
 * Simple entry point demonstrating the payment flow.
 */
public class PaymentController {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        PaymentResult successful = paymentService.processPayment("4111111111", 100.00);
        System.out.println("Successful payment -> " + successful);

        PaymentResult declined = paymentService.processPayment(PaymentService.DECLINED_TEST_CARD, 50.00);
        System.out.println("Declined payment -> " + declined);
        System.out.println("Hello");

        try {
            paymentService.processPayment("4111111111111111", -10.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid amount -> " + e.getMessage());
        }
    }
}
