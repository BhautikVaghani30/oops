package Abstraction.Question_7.src.Interface;

import java.math.BigDecimal;

public abstract class FulfilmentOperation implements CheckoutOperation {
  private final String orderId;
  private final String customerName;
  private final BigDecimal orderAmount;
  private FulfilmentStatus orderStatus = FulfilmentStatus.PENDING;

  protected FulfilmentOperation(
      String orderId, String customerName, BigDecimal orderAmount) {
    if (orderId == null || orderId.isBlank()) {
      throw new IllegalArgumentException("Order ID must not be null or blank");
    }
    if (customerName == null || customerName.isBlank()) {
      throw new IllegalArgumentException("Customer name must not be null or blank");
    }
    if (orderAmount == null || orderAmount.signum() < 0) {
      throw new IllegalArgumentException("Order amount must not be null or negative");
    }
    this.orderId = orderId;
    this.customerName = customerName;
    this.orderAmount = orderAmount;
  }

  public abstract BigDecimal calculateDeliveryFee();

  public final BigDecimal getTotalAmount() {
    return orderAmount.add(calculateDeliveryFee());
  }

  @Override
  public final void processOrder() {
    if (orderStatus != FulfilmentStatus.PENDING) {
      throw new IllegalStateException("Only pending orders can be processed");
    }
    orderStatus = FulfilmentStatus.PROCESSING;
  }

  @Override
  public final void completeOrder() {
    if (orderStatus != FulfilmentStatus.PROCESSING) {
      throw new IllegalStateException("Only processing orders can be completed");
    }
    orderStatus = FulfilmentStatus.COMPLETED;
  }

  @Override
  public final void cancelOrder() {
    if (orderStatus == FulfilmentStatus.COMPLETED) {
      throw new IllegalStateException("Completed orders cannot be cancelled");
    }
    if (orderStatus == FulfilmentStatus.CANCELLED) {
      throw new IllegalStateException("Order is already cancelled");
    }
    orderStatus = FulfilmentStatus.CANCELLED;
  }

  public final String getOrderId() {
    return orderId;
  }

  public final String getCustomerName() {
    return customerName;
  }

  public final BigDecimal getOrderAmount() {
    return orderAmount;
  }

  public final FulfilmentStatus getOrderStatus() {
    return orderStatus;
  }
}
