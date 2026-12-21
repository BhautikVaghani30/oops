package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.FulfilmentOperation;
import Abstraction.Question_7.src.Interface.PickupCodeOperation;

public class PICK extends FulfilmentOperation implements PickupCodeOperation {
  public PICK(String orderId, String customerName, double orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public double calculateDeliveryFee() {
    return 0;
  }

  @Override
  public String generatePickupCode() {
    return "PICK-" + getOrderId();
  }
}
