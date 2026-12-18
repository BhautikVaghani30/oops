package Encapsulation.Question_1.src;

import java.math.BigDecimal;

public class BankAccount {

  private final String accountNumber;
  private final String accountHolderName;
  private BigDecimal balance;

  public BankAccount(String accountNumber, String accountHolderName) {
    this(accountNumber, accountHolderName, BigDecimal.ZERO);
  }

  public BankAccount(String accountNumber, String accountHolderName, BigDecimal balance) {

    if (accountNumber == null || accountNumber.isBlank()) {
      throw new IllegalArgumentException("Invalid account number.");
    }

    if (accountHolderName == null || accountHolderName.isBlank()) {
      throw new IllegalArgumentException("Invalid account holder name.");
    }

    if (balance == null || balance.signum() < 0) {
      throw new IllegalArgumentException("Invalid initial balance.");
    }

    this.accountNumber = accountNumber;
    this.accountHolderName = accountHolderName;
    this.balance = balance;
  }

  public String getAccountNumber() {
    return accountNumber;
  }

  public String getAccountHolderName() {
    return accountHolderName;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void deposit(BigDecimal amount) {
    validateAmount(amount);
    balance = balance.add(amount);
  }

  public void withdraw(BigDecimal amount) {
    validateAmount(amount);

    if (amount.compareTo(balance) > 0) {
      throw new IllegalArgumentException("Insufficient balance.");
    }

    balance = balance.subtract(amount);
  }

  private void validateAmount(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("Amount must be greater than zero.");
    }
  }
}
