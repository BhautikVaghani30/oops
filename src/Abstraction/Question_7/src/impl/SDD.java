package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.DeliverySchedulingOperation;
import Abstraction.Question_7.src.Interface.DeliveryTrackingOperation;
import Abstraction.Question_7.src.Interface.FulfilmentOperation;

public class SDD extends FulfilmentOperation
    implements DeliveryTrackingOperation, DeliverySchedulingOperation {
  public SDD(String orderId, String customerName, double orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public double calculateDeliveryFee() {
    return 10;
  }

  @Override
  public String trackDelivery() {
    return "Tracking " + getOrderId();
  }

  @Override
  public String scheduleDelivery() {
    return "Same-day delivery scheduled for " + getOrderId();
  }
}
