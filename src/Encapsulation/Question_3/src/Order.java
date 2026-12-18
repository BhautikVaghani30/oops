package Encapsulation.Question_3.src;

import java.util.Objects;

public final class Order {
  private final String orderId;
  private final String customerName;
  private final double totalAmount;
  private OrderStatus orderStatus;

  public Order(String orderId, String customerName, double totalAmount) {
    if (totalAmount <= 0) throw new IllegalArgumentException("Total amount cannot be negative");
    if (Objects.isNull(orderId) || orderId.isBlank())
      throw new IllegalArgumentException("Order ID cannot be null or blank");

    this.orderId = orderId;
    this.customerName = customerName;
    this.totalAmount = totalAmount;
    this.orderStatus = OrderStatus.PENDING;
  }

  public String getOrderId() {
    return orderId;
  }

  public String getCustomerName() {
    return customerName;
  }

  public double getTotalAmount() {
    return totalAmount;
  }

  public void confirm() {
    commonCondition();
    if (this.orderStatus.equals(OrderStatus.PENDING)) {
      this.orderStatus = OrderStatus.CONFIRMED;
      return;
    }
    throw new IllegalStateException("Order cannot be confirmed");
  }

  public void cancel() {
    commonCondition();
    if (this.orderStatus.equals(OrderStatus.PENDING)
        || this.orderStatus.equals(OrderStatus.CONFIRMED)) {
      this.orderStatus = OrderStatus.CANCELLED;
      return;
    }
    throw new IllegalStateException("Order cannot be cancelled");
  }

  public void ship() {
    commonCondition();
    if (this.orderStatus.equals(OrderStatus.CONFIRMED)) {
      this.orderStatus = OrderStatus.SHIPPED;
      return;
    }
    throw new IllegalStateException("Order cannot be shipped");
  }

  public void deliver() {
    commonCondition();
    if (this.orderStatus.equals(OrderStatus.SHIPPED)) {
      this.orderStatus = OrderStatus.DELIVERED;
      return;
    }
    throw new IllegalStateException("Order cannot be delivered");
  }

  public void commonCondition() {
    if (this.orderStatus.equals(OrderStatus.DELIVERED)
        || this.orderStatus.equals(OrderStatus.CANCELLED)) {
      throw new IllegalStateException("Order status cannot be change");
    }
  }

  public OrderStatus getStatus() {
    return this.orderStatus;
  }
}
