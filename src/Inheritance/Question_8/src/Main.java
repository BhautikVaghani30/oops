package Inheritance.Question_8.src;

import java.math.BigDecimal;

public class Main {
  private static final BigDecimal REGULAR_RATE = new BigDecimal("0.10");
  private static final BigDecimal PREMIUM_RATE = new BigDecimal("0.20");

  public static void main(String[] args) {
    runRequiredCases();
    runRuntimeStrategyChange();
  }

  private static void runRequiredCases() {
    new PaymentProcessor(new CreditCardPayment(), new PercentageDiscount(REGULAR_RATE))
        .processPayment(new BigDecimal("1000"));

    new PaymentProcessor(new PayPalPayment(), new PercentageDiscount(PREMIUM_RATE))
        .processPayment(new BigDecimal("1000"));

    new PaymentProcessor(new UPIPayment(), new NoDiscount()).processPayment(new BigDecimal("1000"));

    new PaymentProcessor(new CreditCardPayment(), new PercentageDiscount(PREMIUM_RATE))
        .processPayment(new BigDecimal("500"));

    expectInvalidAmount(
        new PaymentProcessor(new PayPalPayment(), new PercentageDiscount(REGULAR_RATE)),
        new BigDecimal("-100"));

    expectInvalidAmount(
        new PaymentProcessor(new UPIPayment(), new PercentageDiscount(PREMIUM_RATE)),
        BigDecimal.ZERO);
  }

  private static void runRuntimeStrategyChange() {
    PaymentProcessor processor =
        new PaymentProcessor(new CreditCardPayment(), new PercentageDiscount(REGULAR_RATE));
    BigDecimal amount = new BigDecimal("1000");

    processor.processPayment(amount);
    processor.setDiscountStrategy(new PercentageDiscount(PREMIUM_RATE));
    processor.processPayment(amount);
    processor.removeDiscount();
    processor.processPayment(amount);
  }

  private static void expectInvalidAmount(PaymentProcessor processor, BigDecimal amount) {
    try {
      processor.processPayment(amount);
      throw new IllegalStateException("Expected invalid payment amount to be rejected");
    } catch (IllegalArgumentException expected) {
      System.out.println("Rejected invalid payment amount: " + amount.toPlainString());
    }
  }
}
