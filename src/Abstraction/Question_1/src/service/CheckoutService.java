package Abstraction.Question_1.src.service;

import Abstraction.Question_1.src.dto.PaymentResult;
import java.math.BigDecimal;
import java.util.Objects;

public final class CheckoutService {
  private final PaymentProcessor paymentProcessor;

  public CheckoutService(PaymentProcessor paymentProcessor) {
    this.paymentProcessor = Objects.requireNonNull(paymentProcessor, "paymentProcessor cannot be null");
  }

  public PaymentResult checkout(BigDecimal amount) {
    return paymentProcessor.processPayment(amount);
  }
}
