package Abstraction.Question_1.src;

import Abstraction.Question_1.src.dto.PaymentResult;
import Abstraction.Question_1.src.impl.ApplePayPayment;
import Abstraction.Question_1.src.impl.CreditCardPayment;
import Abstraction.Question_1.src.impl.KlarnaPayment;
import Abstraction.Question_1.src.impl.PayPalPayment;
import Abstraction.Question_1.src.impl.VenmoPayment;
import Abstraction.Question_1.src.service.CheckoutService;
import Abstraction.Question_1.src.service.PaymentProcessor;
import java.math.BigDecimal;
import java.util.List;

public class main {
  public static void main(String[] args) {
    PaymentProcessor creditCard = new CreditCardPayment("1234567812345678");
    PaymentProcessor paypal = new PayPalPayment("buyer@example.com");
    PaymentProcessor venmo = new VenmoPayment("venmo-auth-token");
    PaymentProcessor klarna = new KlarnaPayment(3);

    checkSuccess(new CheckoutService(creditCard), "25.00");
    checkSuccess(new CheckoutService(paypal), "25.00");
    checkSuccess(new CheckoutService(venmo), "25.00");
    checkSuccess(new CheckoutService(klarna), "100.00");

    expectIllegalArgument(() -> new CreditCardPayment("1234"));
    expectIllegalArgument(() -> new PayPalPayment("not-an-email"));
    expectIllegalArgument(() -> new VenmoPayment(" "));
    expectIllegalArgument(() -> new CheckoutService(new KlarnaPayment(3)).checkout(
        new BigDecimal("30")));
    expectIllegalArgument(() -> new KlarnaPayment(5));

    expectIllegalArgument(() -> new CheckoutService(creditCard).checkout(new BigDecimal("-1")));
    expectIllegalArgument(() -> new CheckoutService(creditCard).checkout(BigDecimal.ZERO));
    expectIllegalArgument(() -> new CheckoutService(creditCard).checkout(null));

    CheckoutService checkout = new CheckoutService(creditCard);
    for (PaymentProcessor processor : List.of(paypal, venmo, klarna)) {
      checkout = new CheckoutService(processor);
      check(checkout.checkout(new BigDecimal("100")).status() == PaymentResult.Status.SUCCESS);
    }

    CheckoutService appleCheckout = new CheckoutService(new ApplePayPayment());
    check(appleCheckout.checkout(new BigDecimal("25")).status() == PaymentResult.Status.SUCCESS);

    System.out.println("All 13 test scenarios passed.");
  }

  private static void checkSuccess(CheckoutService checkout, String amount) {
    PaymentResult result = checkout.checkout(new BigDecimal(amount));
    check(result.status() == PaymentResult.Status.SUCCESS);
    check(result.transactionId() != null && !result.transactionId().isBlank());
    check(result.failureReason() == null);
    check(result.amount().compareTo(new BigDecimal(amount)) == 0);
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
