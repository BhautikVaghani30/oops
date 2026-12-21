package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public abstract class Employee {
  private final String employeeId;
  private final String name;
  private final LocalDate joiningDate;
  private final String department;

  public Employee(String employeeId, String name, LocalDate joiningDate, String department) {
    if (joiningDate == null || joiningDate.isAfter(LocalDate.now())) {
      throw new IllegalArgumentException("Joining date must not be in the future");
    }
    this.employeeId = employeeId;
    this.name = name;
    this.joiningDate = joiningDate;
    this.department = department;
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

  protected BigDecimal getLoyalty(BigDecimal payout) {
    return payout
        .multiply(BigDecimal.valueOf(5))
        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
  }

  public abstract BigDecimal calculateSalary();

  public abstract void displayEmployeeDetails();

  public abstract int calculateYearsOfService();
}
