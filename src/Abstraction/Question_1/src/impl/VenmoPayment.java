package Abstraction.Question_1.src.impl;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;

public final class VenmoPayment implements PaymentProcessor {
  private final String authorizationToken;

  public VenmoPayment(String authorizationToken) {
    if (authorizationToken == null || authorizationToken.isBlank()) {
      throw new IllegalArgumentException("Authorization token cannot be null or blank");
    }
    this.authorizationToken = authorizationToken;
  }

  @Override
  public PaymentResult processPayment(BigDecimal amount) {
    PaymentProcessor.validateAmount(amount);
    return PaymentResult.success(amount);
  }
}
