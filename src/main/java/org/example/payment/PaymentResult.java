package org.example.payment;

/**
 * Represents the outcome of a payment attempt.
 */
public class PaymentResult {

    private final boolean success;
    private final String message;

    private PaymentResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static PaymentResult success(String message) {
        return new PaymentResult(true, message);
    }

    public static PaymentResult failure(String message) {
        return new PaymentResult(false, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return (success ? "SUCCESS" : "FAILURE") + ": " + message;
    }
}
