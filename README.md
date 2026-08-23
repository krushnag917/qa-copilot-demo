# qa-copilot-demo

A very small Java/Maven payment-processing application used as a demo source
repository for the AI QA Copilot project. The code is intentionally kept
simple and readable so it's easy to reason about when testing QA/analysis
tooling against it.

## What it does

The app simulates processing a payment given a card number and an amount:

- A valid card number and a positive amount returns a **success** result.
- A specific "test" card number (`0000000000000000`) always returns a
  **failure** result, simulating a payment declined by the issuer.
- A zero or negative amount is treated as invalid input and causes an
  `IllegalArgumentException` to be thrown.

## Project structure

```
src/main/java/org/example/payment/
  PaymentResult.java      Represents the outcome of a payment (success/failure + message)
  PaymentService.java     Contains processPayment(cardNumber, amount)
  PaymentController.java  Simple entry point demonstrating the payment flow

src/test/java/org/example/payment/
  PaymentServiceTest.java JUnit 5 tests for success, invalid amount, and failure cases
```

## Building and running

This is a standard Maven project.

Build and run the tests:

```
mvn test
```

Compile and run the demo entry point:

```
mvn compile exec:java -Dexec.mainClass="org.example.payment.PaymentController"
```

(Or run `PaymentController.main()` directly from your IDE.)

## Notes

- This is a demo repository — the payment logic is not real and does not
  integrate with any payment provider.
- No retry logic is implemented yet; this may be added later as part of the
  AI QA Copilot project.
