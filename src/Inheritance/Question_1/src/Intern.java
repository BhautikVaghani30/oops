package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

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
    if (calculateYearsOfService() >= 3) {
      return monthlyStipend.add(getLoyalty(monthlyStipend));
    }
    return monthlyStipend;
  }

  @Override
  public void displayEmployeeDetails() {
    System.out.println("Employee ID: " + getEmployeeId());
    System.out.println("Name: " + getName());
    System.out.println("Joining date: " + getJoiningDate());
    System.out.println("Department: " + getDepartment());
    System.out.println("Monthly stipend: " + monthlyStipend.toPlainString());
    System.out.println("Monthly salary: " + calculateSalary().toPlainString());
    System.out.println("Years of service: " + calculateYearsOfService());
  }

  @Override
  public int calculateYearsOfService() {
    return Period.between(this.getJoiningDate(), LocalDate.now()).getYears();
  }
}
