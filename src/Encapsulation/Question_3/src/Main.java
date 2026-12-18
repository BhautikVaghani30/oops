package Encapsulation.Question_3.src;

public class Main {
  public static void main(String[] args) {
    Order order = new Order("ORD-1", "Bhautik", 10000);
    check(order.getStatus() == OrderStatus.PENDING);

    order.confirm();
    check(order.getStatus() == OrderStatus.CONFIRMED);
    order.ship();
    check(order.getStatus() == OrderStatus.SHIPPED);
    order.deliver();
    check(order.getStatus() == OrderStatus.DELIVERED);

    Order pending = new Order("ORD-2", "Ronish", 10000);
    pending.cancel();
    check(pending.getStatus() == OrderStatus.CANCELLED);

    Order confirmed = new Order("ORD-3", "Ronish", 10000);
    confirmed.confirm();
    confirmed.cancel();
    check(confirmed.getStatus() == OrderStatus.CANCELLED);

    Order cannotShip = new Order("ORD-4", "Ronish", 10000);
    expectIllegalState(cannotShip::ship);
    check(cannotShip.getStatus() == OrderStatus.PENDING);

    Order cannotCancelShipped = new Order("ORD-5", "Ronish", 10000);
    cannotCancelShipped.confirm();
    cannotCancelShipped.ship();
    expectIllegalState(cannotCancelShipped::cancel);
    check(cannotCancelShipped.getStatus() == OrderStatus.SHIPPED);

    expectIllegalState(order::cancel);
    check(order.getStatus() == OrderStatus.DELIVERED);
    expectIllegalState(pending::confirm);
    check(pending.getStatus() == OrderStatus.CANCELLED);

    Order alreadyConfirmed = new Order("ORD-6", "Ronish", 10000);
    alreadyConfirmed.confirm();
    expectIllegalState(alreadyConfirmed::confirm);
    check(alreadyConfirmed.getStatus() == OrderStatus.CONFIRMED);

    expectIllegalArgument(() -> new Order("ORD-7", "Ronish", -1));
    expectIllegalArgument(() -> new Order("  ", "Ronish", 10000));

    System.out.println("All 14 checks passed.");
  }

  private static void expectIllegalState(Runnable operation) {
    try {
      operation.run();
    } catch (IllegalStateException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalStateException");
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
      throw new AssertionError("Check failed");
    }
  }
}
