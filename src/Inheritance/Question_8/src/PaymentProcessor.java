package Inheritance.Question_8.src;

import java.math.BigDecimal;
import java.util.Objects;

public class PaymentProcessor {
  private final PaymentMethod paymentMethod;
  private DiscountStrategy discountStrategy;

  public PaymentProcessor(PaymentMethod paymentMethod, DiscountStrategy discountStrategy) {
    this.paymentMethod = Objects.requireNonNull(paymentMethod, "paymentMethod must not be null");
    this.discountStrategy =
        Objects.requireNonNull(discountStrategy, "discountStrategy must not be null");
  }

  public void setDiscountStrategy(DiscountStrategy discountStrategy) {
    this.discountStrategy =
        Objects.requireNonNull(discountStrategy, "discountStrategy must not be null");
  }

  public void removeDiscount() {
    discountStrategy = new NoDiscount();
  }

  public void processPayment(BigDecimal amount) {
    Objects.requireNonNull(amount, "amount must not be null");
    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Payment amount must be greater than zero");
    }

    BigDecimal discountedAmount = discountStrategy.applyDiscount(amount);
    paymentMethod.processPayment(discountedAmount);
  }
}
