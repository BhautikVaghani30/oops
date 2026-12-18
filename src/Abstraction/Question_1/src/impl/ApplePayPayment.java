package Abstraction.Question_1.src.impl;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;

public final class ApplePayPayment implements PaymentProcessor {
  @Override
  public PaymentResult processPayment(BigDecimal amount) {
    PaymentProcessor.validateAmount(amount);
    return PaymentResult.success(amount);
  }
}
