package Encapsulation.Question_6.src;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
  private static final BigDecimal TEN = BigDecimal.TEN;

  public static void main(String[] args) throws Exception {
    BankAccount deposited = account("1000");
    deposited.deposit(new BigDecimal("500"));
    checkBalance(deposited, "1500");

    BankAccount withdrawn = account("1000");
    withdrawn.withdraw(new BigDecimal("300"));
    checkBalance(withdrawn, "700");
    expectIllegalState(() -> withdrawn.withdraw(new BigDecimal("701")));
    checkBalance(withdrawn, "700");

    expectIllegalArgument(() -> deposited.deposit(new BigDecimal("-1")));

    BankAccount contested = account("1000");
    AtomicInteger successfulWithdrawals = new AtomicInteger();
    AtomicInteger rejectedWithdrawals = new AtomicInteger();
    runTogether(
        List.of(
            () -> withdrawAndCount(contested, successfulWithdrawals, rejectedWithdrawals),
            () -> withdrawAndCount(contested, successfulWithdrawals, rejectedWithdrawals)),
        2);
    check(successfulWithdrawals.get() == 1 && rejectedWithdrawals.get() == 1);
    checkBalance(contested, "200");

    BankAccount depositAccount = account("0");
    runTogether(repeated(100, () -> depositAccount.deposit(TEN)), 100);
    checkBalance(depositAccount, "1000");

    BankAccount withdrawalAccount = account("1000");
    runTogether(repeated(100, () -> withdrawalAccount.withdraw(TEN)), 100);
    checkBalance(withdrawalAccount, "0");

    BankAccount mixedAccount = account("1000");
    List<Runnable> mixedOperations = new ArrayList<>();
    mixedOperations.addAll(repeated(50, () -> mixedAccount.deposit(TEN)));
    mixedOperations.addAll(repeated(50, () -> mixedAccount.withdraw(TEN)));
    runTogether(mixedOperations, 100);
    checkBalance(mixedAccount, "1000");

    System.out.println("All 8 test scenarios passed.");
  }

  private static BankAccount account(String balance) {
    return new BankAccount("ACC-1", "Bhautik", new BigDecimal(balance));
  }

  private static List<Runnable> repeated(int count, Runnable operation) {
    List<Runnable> operations = new ArrayList<>(count);
    for (int i = 0; i < count; i++) {
      operations.add(operation);
    }
    return operations;
  }

  private static void runTogether(List<Runnable> operations, int threadCount) throws Exception {
    ExecutorService executor = Executors.newFixedThreadPool(threadCount);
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

  private static void withdrawAndCount(
      BankAccount account, AtomicInteger successes, AtomicInteger rejections) {
    try {
      account.withdraw(new BigDecimal("800"));
      successes.incrementAndGet();
    } catch (IllegalStateException expected) {
      rejections.incrementAndGet();
    }
  }

  private static void checkBalance(BankAccount account, String expected) {
    check(account.getBalance().compareTo(new BigDecimal(expected)) == 0);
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
