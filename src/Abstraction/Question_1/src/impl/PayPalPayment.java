package Abstraction.Question_1.src.impl;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;

public final class PayPalPayment implements PaymentProcessor {
  private final String email;

  public PayPalPayment(String email) {
    if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
      throw new IllegalArgumentException("A valid PayPal email is required");
    }
    this.email = email;
  }

  @Override
  public PaymentResult processPayment(BigDecimal amount) {
    PaymentProcessor.validateAmount(amount);
    return PaymentResult.success(amount);
  }
}
