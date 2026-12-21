package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Intern extends Employee {
  private final BigDecimal monthlyStipend;

  public Intern(
      String employeeId,
      String name,
      LocalDate joiningDate,
      String department,
      BigDecimal monthlyStipend) {
    super(employeeId, name, joiningDate, department);
    this.monthlyStipend = requireNonNegative("Monthly stipend", monthlyStipend);
  }

  public BigDecimal getMonthlyStipend() {
    return monthlyStipend;
  }

  @Override
  public BigDecimal calculateSalary() {
    return monthlyStipend.add(getLoyalty(monthlyStipend));
  }

  @Override
  public void displayEmployeeDetails() {
    super.displayEmployeeDetails();
    System.out.println("Monthly stipend: " + monthlyStipend.toPlainString());
  }
}
