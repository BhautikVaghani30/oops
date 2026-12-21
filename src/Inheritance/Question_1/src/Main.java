package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    run("permanent employee salary", Main::testPermanentSalary);
    run("contract employee salary", Main::testContractSalary);
    run("intern stipend", Main::testInternStipend);
    run("intern loyalty bonus after three years", Main::testInternLoyalty);
    run("reject negative salary", Main::testNegativeSalary);
    run("reject tax above 100 percent", Main::testTaxAboveLimit);
    run("reject negative working hours", Main::testNegativeHours);
    run("reject a future joining date", Main::testFutureJoiningDate);
    run("reject null or blank employee details", Main::testInvalidEmployeeDetails);
    run("process employees polymorphically", Main::testPolymorphicProcessing);
    System.out.println("All 10 employee scenarios passed.");
  }

  private static void testPermanentSalary() {
    Permanent employee =
        new Permanent(
            "P-001",
            "Alex",
            LocalDate.now(),
            "Finance",
            new BigDecimal("3000"),
            new BigDecimal("500"),
            new BigDecimal("10"));
    check(employee.calculateSalary().compareTo(new BigDecimal("3150.00")) == 0);
  }

  private static void testContractSalary() {
    Contract employee =
        new Contract(
            "C-001",
            "Sam",
            LocalDate.now(),
            "Operations",
            new BigDecimal("20"),
            new BigDecimal("160"));
    check(employee.calculateSalary().compareTo(new BigDecimal("3200")) == 0);
  }

  private static void testInternStipend() {
    Intern employee =
        new Intern("I-001", "Jordan", LocalDate.now(), "Engineering", new BigDecimal("1000"));
    check(employee.calculateSalary().compareTo(new BigDecimal("1000")) == 0);
  }

  private static void testInternLoyalty() {
    Intern employee =
        new Intern(
            "I-002",
            "Taylor",
            LocalDate.now().minusYears(3),
            "Engineering",
            new BigDecimal("1000"));
    check(employee.calculateYearsOfService() == 3);
    check(employee.calculateSalary().compareTo(new BigDecimal("1050.00")) == 0);
  }

  private static void testNegativeSalary() {
    expectIllegalArgument(() ->
        new Permanent(
            "P-002",
            "Alex",
            LocalDate.now(),
            "Finance",
            new BigDecimal("-1"),
            BigDecimal.ZERO,
            BigDecimal.TEN));
  }

  private static void testTaxAboveLimit() {
    expectIllegalArgument(() ->
        new Permanent(
            "P-003",
            "Alex",
            LocalDate.now(),
            "Finance",
            new BigDecimal("3000"),
            BigDecimal.ZERO,
            new BigDecimal("101")));
  }

  private static void testNegativeHours() {
    expectIllegalArgument(() ->
        new Contract(
            "C-002",
            "Sam",
            LocalDate.now(),
            "Operations",
            new BigDecimal("20"),
            new BigDecimal("-1")));
  }

  private static void testFutureJoiningDate() {
    expectIllegalArgument(() ->
        new Intern(
            "I-003", "Jordan", LocalDate.now().plusDays(1), "Engineering", new BigDecimal("1000")));
  }

  private static void testInvalidEmployeeDetails() {
    expectIllegalArgument(
        () -> new Intern(" ", "Jordan", LocalDate.now(), "Engineering", new BigDecimal("1000")));
    expectIllegalArgument(
        () -> new Intern("I-005", null, LocalDate.now(), "Engineering", new BigDecimal("1000")));
    expectIllegalArgument(
        () -> new Intern("I-006", "Jordan", LocalDate.now(), " ", new BigDecimal("1000")));
  }

  private static void testPolymorphicProcessing() {
    List<Employee> employees =
        List.of(
            new Permanent(
                "P-004",
                "Alex",
                LocalDate.now(),
                "Finance",
                new BigDecimal("3000"),
                new BigDecimal("500"),
                new BigDecimal("10")),
            new Contract(
                "C-003",
                "Sam",
                LocalDate.now(),
                "Operations",
                new BigDecimal("20"),
                new BigDecimal("160")),
            new Intern("I-004", "Jordan", LocalDate.now(), "Engineering", new BigDecimal("1000")));

    for (Employee employee : employees) {
      check(employee.calculateSalary().signum() >= 0);
      employee.displayEmployeeDetails();
    }
  }

  private static void run(String name, Runnable test) {
    test.run();
    System.out.println("PASS: " + name);
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Employee scenario failed");
    }
  }

  private static void expectIllegalArgument(Runnable action) {
    try {
      action.run();
    } catch (IllegalArgumentException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalArgumentException");
  }
}
