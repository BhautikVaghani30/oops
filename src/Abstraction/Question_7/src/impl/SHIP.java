package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.DeliveryTrackingOperation;
import Abstraction.Question_7.src.Interface.FulfilmentOperation;

public class SHIP extends FulfilmentOperation implements DeliveryTrackingOperation {
  public SHIP(String orderId, String customerName, double orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public double calculateDeliveryFee() {
    return 5;
  }

  @Override
  public String trackDelivery() {
    return "Tracking " + getOrderId();
  }
}
