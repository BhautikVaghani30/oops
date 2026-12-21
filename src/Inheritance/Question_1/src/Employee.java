package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;

public abstract class Employee {
  private final String employeeId;
  private final String name;
  private final LocalDate joiningDate;
  private final String department;

  public Employee(String employeeId, String name, LocalDate joiningDate, String department) {
    this.employeeId = requireNonBlank("Employee ID", employeeId);
    this.name = requireNonBlank("Name", name);
    this.department = requireNonBlank("Department", department);
    if (joiningDate == null || joiningDate.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException("Joining date must not be in the future");
    }
    this.joiningDate = joiningDate;
  }

  public String getEmployeeId() {
    return employeeId;
  }

  public String getName() {
    return name;
  }

  public LocalDate getJoiningDate() {
    return joiningDate;
  }

  public String getDepartment() {
    return department;
  }

  protected static BigDecimal requireNonNegative(String fieldName, BigDecimal value) {
    if (value == null || value.signum() < 0) {
      throw new IllegalArgumentException(fieldName + " must not be null or negative");
    }
    return value;
  }

  private static String requireNonBlank(String fieldName, String value) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException(fieldName + " must not be null or blank");
    }
    return value;
  }

  protected final BigDecimal getLoyalty(BigDecimal payout) {
    if (calculateYearsOfService() < 3) {
      return BigDecimal.ZERO;
    }
    return payout
        .multiply(BigDecimal.valueOf(5))
        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
  }

  public abstract BigDecimal calculateSalary();

  public void displayEmployeeDetails() {
    System.out.println("Employee ID: " + employeeId);
    System.out.println("Name: " + name);
    System.out.println("Joining date: " + joiningDate);
    System.out.println("Department: " + department);
    System.out.println("Calculated salary: " + calculateSalary().toPlainString());
    System.out.println("Years of service: " + calculateYearsOfService());
  }

  public final int calculateYearsOfService() {
    return Period.between(joiningDate, LocalDate.now()).getYears();
  }
}
