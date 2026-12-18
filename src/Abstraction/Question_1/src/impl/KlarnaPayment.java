package Abstraction.Question_1.src.impl;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;

public final class KlarnaPayment implements PaymentProcessor {
  private static final BigDecimal MINIMUM_AMOUNT = BigDecimal.valueOf(50);

    public KlarnaPayment(int installments) {
    if (installments != 3 && installments != 4) {
      throw new IllegalArgumentException("Klarna supports 3 or 4 installments");
    }
    }

  @Override
  public PaymentResult processPayment(BigDecimal amount) {
    PaymentProcessor.validateAmount(amount);
    if (amount.compareTo(MINIMUM_AMOUNT) < 0) {
      throw new IllegalArgumentException("Klarna payments must be at least 50");
    }
    return PaymentResult.success(amount);
  }
}
