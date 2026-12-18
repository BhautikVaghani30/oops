package Abstraction.Question_1.src.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResult(
    String transactionId, BigDecimal amount, Status status, String failureReason) {

  public PaymentResult {
    if (transactionId == null || transactionId.isBlank()) {
      throw new IllegalArgumentException("Transaction ID cannot be null or blank");
    }
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Amount must be greater than zero");
    }
    if (status == null) {
      throw new IllegalArgumentException("Status cannot be null");
    }
    if (status == Status.FAILED && (failureReason == null || failureReason.isBlank())) {
      throw new IllegalArgumentException("Failed payments require a failure reason");
    }
    if (status == Status.SUCCESS && failureReason != null) {
      throw new IllegalArgumentException("Successful payments cannot have a failure reason");
    }
  }

  public static PaymentResult success(BigDecimal amount) {
    return new PaymentResult(UUID.randomUUID().toString(), amount, Status.SUCCESS, null);
  }

  public enum Status {
    SUCCESS,
    FAILED
  }
}
