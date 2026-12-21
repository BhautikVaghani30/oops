package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.FulfilmentOperation;
import Abstraction.Question_7.src.Interface.PickupCodeOperation;

import java.math.BigDecimal;

public class PICK extends FulfilmentOperation implements PickupCodeOperation {
  public PICK(String orderId, String customerName, BigDecimal orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public BigDecimal calculateDeliveryFee() {
    return BigDecimal.ZERO;
  }

  @Override
  public String generatePickupCode() {
    return "PICK-" + getOrderId();
  }
}
