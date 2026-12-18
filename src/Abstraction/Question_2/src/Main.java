package Abstraction.Question_2.src;

import Abstraction.Question_2.src.dto.NotificationRequest;
import Abstraction.Question_2.src.dto.NotificationResult;
import Abstraction.Question_2.src.impl.EmailSender;
import Abstraction.Question_2.src.impl.PushNotificationSender;
import Abstraction.Question_2.src.impl.SmsSender;
import Abstraction.Question_2.src.impl.WhatsAppSender;
import Abstraction.Question_2.src.service.NotificationService;

public class Main {
  public static void main(String[] args) {
    NotificationRequest emailRequest =
        new NotificationRequest("customer@example.com", "Your order is ready");
    check(
        new NotificationService(new EmailSender()).send(emailRequest).status()
            == NotificationResult.Status.SUCCESS);

    NotificationRequest smsRequest =
        new NotificationRequest("+447123456789", "Your verification code is 123456");
    check(
        new NotificationService(new SmsSender()).send(smsRequest).status()
            == NotificationResult.Status.SUCCESS);

    NotificationRequest whatsappRequest =
        new NotificationRequest("+447123456789", "Hello from our support team");
    check(
        new NotificationService(new WhatsAppSender()).send(whatsappRequest).status()
            == NotificationResult.Status.SUCCESS);

    expectIllegalArgument(
        () ->
            new NotificationService(new EmailSender())
                .send(new NotificationRequest("not-an-email", "Hello")));

    expectIllegalArgument(
        () ->
            new NotificationService(new SmsSender())
                .send(new NotificationRequest("+12345678901", "Hello")));

    expectIllegalArgument(
        () ->
            new NotificationService(new SmsSender())
                .send(new NotificationRequest("+447123456789", "x".repeat(161))));

    expectIllegalArgument(
        () ->
            new NotificationService(new WhatsAppSender())
                .send(new NotificationRequest("+447123456789", "x".repeat(4097))));
    expectIllegalArgument(() -> new NotificationRequest(null, "Message"));
    expectIllegalArgument(() -> new NotificationRequest("customer@example.com", "  "));

    NotificationResult failed =
        new NotificationService(new EmailSender(true)).send(emailRequest);
    check(failed.status() == NotificationResult.Status.FAILED);
    check(failed.failureReason() != null && !failed.failureReason().isBlank());

    NotificationResult pushResult =
        new NotificationService(new PushNotificationSender())
            .send(new NotificationRequest("device-token-123", "New message"));
    check(pushResult.status() == NotificationResult.Status.SUCCESS);

    System.out.println("All 11 test scenarios passed.");
  }

  private static void expectIllegalArgument(Runnable operation) {
    try {
      operation.run();
    } catch (IllegalArgumentException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalArgumentException");
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Test failed");
    }
  }
}
