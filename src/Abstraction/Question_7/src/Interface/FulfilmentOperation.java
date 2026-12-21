package Abstraction.Question_7.src.Interface;

public abstract class FulfilmentOperation implements CheckoutOperation {
  private final String orderId;
  private final String customerName;
  private final double orderAmount;
  private String orderStatus = "PENDING";

  protected FulfilmentOperation(String orderId, String customerName, double orderAmount) {
    if (orderId == null || orderId.isBlank()) {
      throw new IllegalArgumentException("Order ID must not be null or blank");
    }
    if (customerName == null || customerName.isBlank()) {
      throw new IllegalArgumentException("Customer name must not be null or blank");
    }
    if (!Double.isFinite(orderAmount) || orderAmount < 0) {
      throw new IllegalArgumentException("Order amount must be finite and non-negative");
    }
    this.orderId = orderId;
    this.customerName = customerName;
    this.orderAmount = orderAmount;
  }

  public abstract double calculateDeliveryFee();

  public final double getTotalAmount() {
    return orderAmount + calculateDeliveryFee();
  }

  @Override
  public final void processOrder() {
    if (!"PENDING".equals(orderStatus)) {
      throw new IllegalStateException("Only pending orders can be processed");
    }
    orderStatus = "PROCESSING";
  }

  @Override
  public final void cancelOrder() {
    if ("CANCELLED".equals(orderStatus)) {
      throw new IllegalStateException("Order is already cancelled");
    }
    orderStatus = "CANCELLED";
  }

  public final String getOrderId() {
    return orderId;
  }

  public final String getCustomerName() {
    return customerName;
  }

  public final double getOrderAmount() {
    return orderAmount;
  }

  public final String getOrderStatus() {
    return orderStatus;
  }
}
