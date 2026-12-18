package Encapsulation.Question_1.src;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {

  public static void main(String[] args) {

    final List<String> a = new ArrayList<>();

    a.add("Java");

    List<String> b = a;

    b.add("Python");

    b = new ArrayList<>();

    b.add("Spring Boot");

    System.out.println(a);
    System.out.println(b);

    BankAccount account = new BankAccount(
            "123456789",
            "Bhautik",
            new BigDecimal("1000.00")
    );

    System.out.println("Account Number: " + account.getAccountNumber());
    System.out.println("Account Holder: " + account.getAccountHolderName());
    System.out.println("Initial Balance: " + account.getBalance());

    // Valid deposit
    account.deposit(new BigDecimal("500.00"));
    System.out.println("After Deposit: " + account.getBalance());

    // Valid withdrawal
    account.withdraw(new BigDecimal("300.00"));
    System.out.println("After Withdrawal: " + account.getBalance());

    // Invalid deposit
    try {
      account.deposit(new BigDecimal("-500.00"));
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }

    // Insufficient balance
    try {
      account.withdraw(new BigDecimal("5000.00"));
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }

    System.out.println("Final Balance: " + account.getBalance());
  }
}