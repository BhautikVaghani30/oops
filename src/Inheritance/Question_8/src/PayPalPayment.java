package Inheritance.Question_8.src;

import java.math.BigDecimal;

public class PayPalPayment implements PaymentMethod {
  @Override
  public void processPayment(BigDecimal amount) {
    System.out.println("Payment successful: " + amount.stripTrailingZeros().toPlainString());
  }
}
