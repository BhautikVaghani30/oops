package Encapsulation.Questtion_5.src;

import java.math.BigDecimal;

public class Employee {
  private static final BigDecimal MIN_INCREMENT_PERCENTAGE = BigDecimal.ONE;
  private static final BigDecimal MAX_INCREMENT_PERCENTAGE = BigDecimal.valueOf(30);

  private final String name;
  private BigDecimal salary;
  private Promotion designation;

  public Employee(String name, BigDecimal salary, Promotion designation) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Employee name cannot be null or blank");
    }
    if (salary == null || salary.signum() <= 0) {
      throw new IllegalArgumentException("Initial salary must be greater than zero");
    }
    if (designation == null) {
      throw new IllegalArgumentException("Designation cannot be null");
    }
    this.name = name;
    this.salary = salary;
    this.designation = designation;
  }

  public String getName() {
    return name;
  }

  public BigDecimal getSalary() {
    return salary;
  }

  public void increment(BigDecimal percentage) {
    if (percentage == null
        || percentage.compareTo(MIN_INCREMENT_PERCENTAGE) < 0
        || percentage.compareTo(MAX_INCREMENT_PERCENTAGE) > 0) {
      throw new IllegalArgumentException(
          "Salary increments must be between 1% and 30%, inclusive.");
    }
    BigDecimal increase = salary.multiply(percentage).movePointLeft(2);
    salary = salary.add(increase);
  }

  public Promotion getDesignation() {
    return designation;
  }

  public void promote() {
    Promotion next = designation.next();
    if (next == null) {
      throw new IllegalStateException("Tech Lead is the highest designation");
    }
    designation = next;
  }

  public enum Promotion {
    JUNIOR_DEVELOPER,
    DEVELOPER,
    SENIOR_DEVELOPER,
    TECH_LEAD;

    private Promotion next() {
      return switch (this) {
        case JUNIOR_DEVELOPER -> DEVELOPER;
        case DEVELOPER -> SENIOR_DEVELOPER;
        case SENIOR_DEVELOPER -> TECH_LEAD;
        case TECH_LEAD -> null;
      };
    }
  }
}
