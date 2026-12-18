package Encapsulation.Question_7.src;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class PaymentTransaction {
  private final String transactionId;
  private final String orderId;
  private final BigDecimal amount;
  private final LocalDateTime createdAt;

  private PaymentStatus status;
  private LocalDateTime completedAt;
  private String failureReason;

  public PaymentTransaction(String transactionId, String orderId, BigDecimal amount) {
    if (transactionId == null || transactionId.isBlank()) {
      throw new IllegalArgumentException("Transaction id cannot be null or blank");
    }
    if (orderId == null || orderId.isBlank()) {
      throw new IllegalArgumentException("Order id cannot be null or blank");
    }
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Amount must be greater than zero");
    }
    this.transactionId = transactionId;
    this.orderId = orderId;
    this.amount = amount;
    this.status = PaymentStatus.PENDING;
    this.createdAt = LocalDateTime.now();
  }

  public synchronized void markSuccess() {
    ensurePending();
    this.completedAt = LocalDateTime.now();
    this.status = PaymentStatus.SUCCESS;
  }

  public synchronized void markFailed(String reason) {
    ensurePending();
    if (reason == null || reason.isBlank()) {
      throw new IllegalArgumentException("Failure reason cannot be null or blank");
    }
    this.failureReason = reason;
    this.completedAt = LocalDateTime.now();
    this.status = PaymentStatus.FAILED;
  }

  private void ensurePending() {
    if (status != PaymentStatus.PENDING) {
      throw new IllegalStateException("Transaction has already been completed");
    }
  }

  public synchronized PaymentStatus getStatus() {
    return status;
  }

  public synchronized boolean isCompleted() {
    return status != PaymentStatus.PENDING;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public String getOrderId() {
    return orderId;
  }

  public String getTransactionId() {
    return transactionId;
  }

  public synchronized LocalDateTime getCompletedAt() {
    return completedAt;
  }

  public synchronized String getFailureReason() {
    return failureReason;
  }
}
