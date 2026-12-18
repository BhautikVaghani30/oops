package Abstraction.Question_2.src.dto;

public record NotificationRequest(String recipient, String message) {
  public NotificationRequest {
    if (recipient == null || recipient.isBlank()) {
      throw new IllegalArgumentException("Recipient cannot be null or blank");
    }
    if (message == null || message.isBlank()) {
      throw new IllegalArgumentException("Message cannot be null or blank");
    }
  }
}
