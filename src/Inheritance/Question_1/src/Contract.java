package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.time.LocalDate;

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
    return payout.add(getLoyalty(payout));
  }

  @Override
  public void displayEmployeeDetails() {
    super.displayEmployeeDetails();
    System.out.println("Hourly rate: " + hourlyRate.toPlainString());
    System.out.println("Hours worked: " + hoursWorked.toPlainString());
  }
}
