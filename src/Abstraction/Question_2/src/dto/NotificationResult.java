package Abstraction.Question_2.src.dto;

import java.util.UUID;

public record NotificationResult(String notificationId, Status status, String failureReason) {
  public NotificationResult {
    if (notificationId == null || notificationId.isBlank()) {
      throw new IllegalArgumentException("Notification ID cannot be null or blank");
    }
    if (status == null) {
      throw new IllegalArgumentException("Status cannot be null");
    }
    if (status == Status.FAILED && (failureReason == null || failureReason.isBlank())) {
      throw new IllegalArgumentException("Failed notifications require a failure reason");
    }
    if (status == Status.SUCCESS && failureReason != null) {
      throw new IllegalArgumentException("Successful notifications cannot have a failure reason");
    }
  }

  public static NotificationResult success() {
    return new NotificationResult(UUID.randomUUID().toString(), Status.SUCCESS, null);
  }

  public static NotificationResult failed(String reason) {
    return new NotificationResult(UUID.randomUUID().toString(), Status.FAILED, reason);
  }

  public enum Status {
    SUCCESS,
    FAILED
  }
}
