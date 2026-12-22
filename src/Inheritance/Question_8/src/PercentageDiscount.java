package Inheritance.Question_8.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class PercentageDiscount implements DiscountStrategy {
  private static final BigDecimal ONE_HUNDRED_PERCENT = BigDecimal.ONE;

  private final BigDecimal rate;

  public PercentageDiscount(BigDecimal rate) {
    Objects.requireNonNull(rate, "rate must not be null");
    if (rate.compareTo(BigDecimal.ZERO) < 0 || rate.compareTo(ONE_HUNDRED_PERCENT) > 0) {
      throw new IllegalArgumentException("Discount rate must be between 0 and 1");
    }
    this.rate = rate;
  }

  @Override
  public BigDecimal applyDiscount(BigDecimal amount) {
    BigDecimal remainingRate = BigDecimal.ONE.subtract(rate);
    return amount.multiply(remainingRate).setScale(2, RoundingMode.HALF_UP);
  }
}
