package Abstraction.Question_7.src.impl;

import Abstraction.Question_7.src.Interface.DeliverySchedulingOperation;
import Abstraction.Question_7.src.Interface.DeliveryTrackingOperation;
import Abstraction.Question_7.src.Interface.FulfilmentOperation;

import java.math.BigDecimal;

public class SDD extends FulfilmentOperation
    implements DeliveryTrackingOperation, DeliverySchedulingOperation {
  public SDD(String orderId, String customerName, BigDecimal orderAmount) {
    super(orderId, customerName, orderAmount);
  }

  @Override
  public BigDecimal calculateDeliveryFee() {
    return BigDecimal.TEN;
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
