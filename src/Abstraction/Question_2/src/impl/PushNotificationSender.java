package Abstraction.Question_2.src.impl;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.service.NotificationSender;

public final class PushNotificationSender extends NotificationSender {
  public PushNotificationSender() {}

  public PushNotificationSender(boolean simulateFailure) {
    super(simulateFailure);
  }

  @Override
  protected void validateChannel(NotificationRequest request) {
    if (request.recipient().isBlank()) {
      throw new IllegalArgumentException("Push recipient cannot be blank");
    }
  }
}
