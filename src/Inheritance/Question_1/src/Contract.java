package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;

public class Contract extends Employee {
  private final BigDecimal hourlyRate;
  private final BigDecimal hoursWorked;

  public Contract(
      String employeeId,
      String name,
      LocalDate joiningDate,
      String department,
      BigDecimal hourlyRate,
      BigDecimal hoursWorked) {
    super(employeeId, name, joiningDate, department);
    this.hourlyRate = requireNonNegative("Hourly rate", hourlyRate);
    this.hoursWorked = requireNonNegative("Hours worked", hoursWorked);
  }

  public BigDecimal getHourlyRate() {
    return hourlyRate;
  }

  public BigDecimal getHoursWorked() {
    return hoursWorked;
  }

  @Override
  public BigDecimal calculateSalary() {
    BigDecimal payout = hourlyRate.multiply(hoursWorked);
    if (calculateYearsOfService() >= 3) {
      return payout.add(getLoyalty(payout));
    }
    return payout;
  }

  @Override
  public void displayEmployeeDetails() {
    System.out.println("Employee ID: " + getEmployeeId());
    System.out.println("Name: " + getName());
    System.out.println("Joining date: " + getJoiningDate());
    System.out.println("Department: " + getDepartment());
    System.out.println("Hourly rate: " + hourlyRate.toPlainString());
    System.out.println("Hours worked: " + hoursWorked.toPlainString());
    System.out.println("Monthly salary: " + calculateSalary().toPlainString());
    System.out.println("Years of service: " + calculateYearsOfService());
  }

  @Override
  public int calculateYearsOfService() {
    return Period.between(this.getJoiningDate(), LocalDate.now()).getYears();
  }
}
