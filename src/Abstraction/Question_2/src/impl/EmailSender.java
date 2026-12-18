package Abstraction.Question_2.src.impl;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.service.NotificationSender;

public final class EmailSender extends NotificationSender {
  public EmailSender() {}

  public EmailSender(boolean simulateFailure) {
    super(simulateFailure);
  }

  @Override
  protected void validateChannel(NotificationRequest request) {
    String email = request.recipient();
    if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
      throw new IllegalArgumentException("Invalid email address");
    }
  }
}
