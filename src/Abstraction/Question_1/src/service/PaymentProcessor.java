package Abstraction.Question_1.src.service;

import Abstraction.Question_1.src.dto.PaymentResult;
import java.math.BigDecimal;

public interface PaymentProcessor {
  PaymentResult processPayment(BigDecimal amount);

  static void validateAmount(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Payment amount must be greater than zero");
    }
  }
}
