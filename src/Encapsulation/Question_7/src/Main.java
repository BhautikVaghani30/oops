package Encapsulation.Question_7.src;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
  public static void main(String[] args) throws Exception {
    PaymentTransaction pending = transaction("TX-1");
    check(pending.getStatus() == PaymentStatus.PENDING);

    PaymentTransaction successful = transaction("TX-2");
    successful.markSuccess();
    check(successful.getStatus() == PaymentStatus.SUCCESS);

    PaymentTransaction failed = transaction("TX-3");
    failed.markFailed("Card declined");
    check(failed.getStatus() == PaymentStatus.FAILED);

    expectIllegalState(() -> successful.markFailed("Declined"));
    check(successful.getStatus() == PaymentStatus.SUCCESS);

    expectIllegalState(failed::markSuccess);
    check(failed.getStatus() == PaymentStatus.FAILED);

    expectIllegalState(successful::markSuccess);
    expectIllegalArgument(() -> transaction("TX-4", new BigDecimal("-1")));
    expectIllegalArgument(() -> transaction("TX-5").markFailed("  "));

    check(pending.getCompletedAt() == null);
    check(successful.getCompletedAt() != null && failed.getCompletedAt() != null);

    PaymentTransaction concurrent = transaction("TX-6");
    AtomicInteger successes = new AtomicInteger();
    AtomicInteger rejections = new AtomicInteger();
    runTogether(
        List.of(
            () -> completeSuccessfully(concurrent, successes, rejections),
            () -> completeSuccessfully(concurrent, successes, rejections)));
    check(successes.get() == 1 && rejections.get() == 1);
    check(concurrent.getStatus() == PaymentStatus.SUCCESS);
    check(concurrent.getCompletedAt() != null);

    System.out.println("All 12 test scenarios passed.");
  }

  private static PaymentTransaction transaction(String id) {
    return transaction(id, new BigDecimal("125.00"));
  }

  private static PaymentTransaction transaction(String id, BigDecimal amount) {
    return new PaymentTransaction(id, "ORD-1", amount);
  }

  private static void completeSuccessfully(
      PaymentTransaction transaction, AtomicInteger successes, AtomicInteger rejections) {
    try {
      transaction.markSuccess();
      successes.incrementAndGet();
    } catch (IllegalStateException expected) {
      rejections.incrementAndGet();
    }
  }

  private static void runTogether(List<Runnable> operations) throws Exception {
    ExecutorService executor = Executors.newFixedThreadPool(operations.size());
    CountDownLatch ready = new CountDownLatch(operations.size());
    CountDownLatch start = new CountDownLatch(1);
    List<Future<?>> futures = new ArrayList<>(operations.size());
    try {
      for (Runnable operation : operations) {
        futures.add(
            executor.submit(() -> {
              ready.countDown();
              start.await();
              operation.run();
              return null;
            }));
      }
      ready.await();
      start.countDown();
      for (Future<?> future : futures) {
        future.get();
      }
    } finally {
      executor.shutdownNow();
    }
  }

  private static void expectIllegalArgument(Runnable operation) {
    try {
      operation.run();
    } catch (IllegalArgumentException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalArgumentException");
  }

  private static void expectIllegalState(Runnable operation) {
    try {
      operation.run();
    } catch (IllegalStateException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalStateException");
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Test failed");
    }
  }
}
