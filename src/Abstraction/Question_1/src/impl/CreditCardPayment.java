package Abstraction.Question_1.src.impl;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;

public final class CreditCardPayment implements PaymentProcessor {
  private final String cardNumber;

  public CreditCardPayment(String cardNumber) {
    if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
      throw new IllegalArgumentException("Card number must contain exactly 16 digits");
    }
    this.cardNumber = cardNumber;
  }

  @Override
  public PaymentResult processPayment(BigDecimal amount) {
    PaymentProcessor.validateAmount(amount);
    return PaymentResult.success(amount);
  }
}
