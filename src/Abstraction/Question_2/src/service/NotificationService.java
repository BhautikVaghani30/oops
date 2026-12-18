package Abstraction.Question_2.src.service;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.dto.NotificationResult;
import java.util.Objects;

public final class NotificationService {
  private final NotificationSender sender;

  public NotificationService(NotificationSender sender) {
    this.sender = Objects.requireNonNull(sender, "sender cannot be null");
  }

  public NotificationResult send(NotificationRequest request) {
    return sender.sendNotification(request);
  }
}
