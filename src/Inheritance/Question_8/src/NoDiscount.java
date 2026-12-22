package Inheritance.Question_8.src;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class NoDiscount implements DiscountStrategy {
  @Override
  public BigDecimal applyDiscount(BigDecimal amount) {
    return amount.setScale(2, RoundingMode.HALF_UP);
  }
}
