package Abstraction.Question_2.src.impl;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.service.NotificationSender;

public final class SmsSender extends NotificationSender {
  private static final int MAX_MESSAGE_LENGTH = 160;

  public SmsSender() {}

  public SmsSender(boolean simulateFailure) {
    super(simulateFailure);
  }

  @Override
  protected void validateChannel(NotificationRequest request) {
    if (!request.recipient().matches("^\\+447\\d{9}$")) {
      throw new IllegalArgumentException("Recipient must be a UK mobile number in +447 format");
    }
    if (messageLength(request.message()) > MAX_MESSAGE_LENGTH) {
      throw new IllegalArgumentException("SMS messages cannot exceed 160 characters");
    }
  }
}
