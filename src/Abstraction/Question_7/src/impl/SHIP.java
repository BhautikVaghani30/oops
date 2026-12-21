package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.DeliveryTrackingOperation;
import Abstraction.Question_7.src.Interface.FulfilmentOperation;

import java.math.BigDecimal;

public class SHIP extends FulfilmentOperation implements DeliveryTrackingOperation {
  public SHIP(String orderId, String customerName, BigDecimal orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public BigDecimal calculateDeliveryFee() {
    return BigDecimal.valueOf(5);
  }

  @Override
  public String trackDelivery() {
    return "Tracking " + getOrderId();
  }
}
