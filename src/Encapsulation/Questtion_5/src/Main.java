package Encapsulation.Questtion_5.src;

import java.math.BigDecimal;
import java.util.Arrays;

public class Main {
  public static void main(String[] args) {
    Employee employee =
        new Employee("Bhautik", new BigDecimal("30000"), Employee.Promotion.JUNIOR_DEVELOPER);
    check(employee.getSalary().compareTo(new BigDecimal("30000")) == 0);

    employee.increment(new BigDecimal("10"));
    check(employee.getSalary().compareTo(new BigDecimal("33000")) == 0);

    employee.increment(new BigDecimal("30"));
    check(employee.getSalary().compareTo(new BigDecimal("42900")) == 0);

    expectIllegalArgument(() -> employee.increment(new BigDecimal("40")));
    check(employee.getSalary().compareTo(new BigDecimal("42900")) == 0);
    expectIllegalArgument(() -> employee.increment(new BigDecimal("-10")));
    check(employee.getSalary().compareTo(new BigDecimal("42900")) == 0);
    expectIllegalArgument(() -> employee.increment(BigDecimal.ZERO));
    check(employee.getSalary().compareTo(new BigDecimal("42900")) == 0);

    employee.promote();
    check(employee.getDesignation() == Employee.Promotion.DEVELOPER);
    employee.promote();
    check(employee.getDesignation() == Employee.Promotion.SENIOR_DEVELOPER);

    check(
        Arrays.stream(Employee.class.getMethods())
            .noneMatch(method -> method.getName().equals("promotion")));
    employee.promote();
    check(employee.getDesignation() == Employee.Promotion.TECH_LEAD);
    expectIllegalState(employee::promote);
    check(employee.getDesignation() == Employee.Promotion.TECH_LEAD);

    expectIllegalArgument(
        () -> new Employee("Bhautik", new BigDecimal("-1"), Employee.Promotion.JUNIOR_DEVELOPER));
    expectIllegalArgument(
        () -> new Employee("Bhautik", BigDecimal.ZERO, Employee.Promotion.JUNIOR_DEVELOPER));
    expectIllegalArgument(
        () -> new Employee("  ", new BigDecimal("30000"), Employee.Promotion.JUNIOR_DEVELOPER));
    expectIllegalArgument(() -> new Employee("Bhautik", new BigDecimal("30000"), null));

    System.out.println("All employee checks passed.");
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
