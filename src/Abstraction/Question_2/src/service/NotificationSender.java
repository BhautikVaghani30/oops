package Abstraction.Question_2.src.service;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.dto.NotificationResult;

public abstract class NotificationSender {
  private static final String SIMULATED_FAILURE_REASON = "Simulated delivery failure";

  private final boolean simulateFailure;

  protected NotificationSender() {
    this(false);
  }

  protected NotificationSender(boolean simulateFailure) {
    this.simulateFailure = simulateFailure;
  }

  public final NotificationResult sendNotification(NotificationRequest request) {
    validateCommonRequest(request);
    validateChannel(request);
    if (simulateFailure) {
      return NotificationResult.failed(SIMULATED_FAILURE_REASON);
    }
    return NotificationResult.success();
  }

  protected abstract void validateChannel(NotificationRequest request);

  private static void validateCommonRequest(NotificationRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("Notification request cannot be null");
    }
    if (request.recipient() == null || request.recipient().isBlank()) {
      throw new IllegalArgumentException("Recipient cannot be null or blank");
    }
    if (request.message() == null || request.message().isBlank()) {
      throw new IllegalArgumentException("Message cannot be null or blank");
    }
  }

  protected static int messageLength(String message) {
    return message.codePointCount(0, message.length());
  }
}
