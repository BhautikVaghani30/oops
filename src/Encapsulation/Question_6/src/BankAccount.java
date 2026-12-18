package Encapsulation.Question_6.src;

import java.math.BigDecimal;

public final class BankAccount {
  private final String accountNumber;
  private final String accountHolderName;
  private BigDecimal balance;

  public BankAccount(String accountNumber, String accountHolderName) {
    this(accountNumber, accountHolderName, BigDecimal.ZERO);
  }

  public BankAccount(String accountNumber, String accountHolderName, BigDecimal balance) {
    if (accountNumber == null || accountNumber.isBlank()) {
      throw new IllegalArgumentException("Account number cannot be null or blank");
    }
    if (accountHolderName == null || accountHolderName.isBlank()) {
      throw new IllegalArgumentException("Account holder name cannot be null or blank");
    }
    if (balance == null || balance.signum() < 0) {
      throw new IllegalArgumentException("Balance cannot be null or negative");
    }
    this.accountNumber = accountNumber;
    this.accountHolderName = accountHolderName;
    this.balance = balance;
  }

  public String getAccountNumber() {
    return this.accountNumber;
  }

  public String getAccountHolderName() {
    return this.accountHolderName;
  }

  public synchronized BigDecimal getBalance() {
    return balance;
  }

  public synchronized void deposit(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Deposit amount must be positive");
    }
    balance = balance.add(amount);
  }

  public synchronized void withdraw(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Withdrawal amount must be positive");
    }
    if (balance.compareTo(amount) < 0) {
      throw new IllegalStateException("Insufficient funds");
    }
    balance = balance.subtract(amount);
  }
}
