package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;

public class Permanent extends Employee {
  private final BigDecimal monthlySalary;
  private final BigDecimal bonus;
  private final BigDecimal taxPercentage;

  public Permanent(
      String employeeId,
      String name,
      LocalDate joiningDate,
      String department,
      BigDecimal monthlySalary,
      BigDecimal bonus,
      BigDecimal taxPercentage) {
    super(employeeId, name, joiningDate, department);
    this.monthlySalary = requireNonNegative("Monthly salary", monthlySalary);
    this.bonus = requireNonNegative("Bonus", bonus);
    this.taxPercentage = requireNonNegative("Tax percentage", taxPercentage);
    if (taxPercentage.compareTo(BigDecimal.valueOf(100)) > 0) {
      throw new IllegalArgumentException("Tax percentage must not exceed 100");
    }
  }

  public BigDecimal getMonthlySalary() {
    return monthlySalary;
  }

  public BigDecimal getBonus() {
    return bonus;
  }

  public BigDecimal getTaxPercentage() {
    return taxPercentage;
  }

  @Override
  public BigDecimal calculateSalary() {
    BigDecimal grossSalary = monthlySalary.add(bonus);
    BigDecimal tax =
        grossSalary
            .multiply(taxPercentage)
            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

    BigDecimal payout = grossSalary.subtract(tax);
    if (calculateYearsOfService() >= 3) {
      payout = payout.add(getLoyalty(payout));
    }
    return payout;
  }

  @Override
  public void displayEmployeeDetails() {
    System.out.println("Employee ID: " + getEmployeeId());
    System.out.println("Name: " + getName());
    System.out.println("Joining date: " + getJoiningDate());
    System.out.println("Department: " + getDepartment());
    System.out.println("Monthly salary: " + monthlySalary.toPlainString());
    System.out.println("Bonus: " + bonus.toPlainString());
    System.out.println("Tax percentage: " + taxPercentage.toPlainString());
    System.out.println("Net salary: " + calculateSalary().toPlainString());
    System.out.println("Years of service: " + calculateYearsOfService());
  }

  @Override
  public int calculateYearsOfService() {
    return Period.between(getJoiningDate(), LocalDate.now()).getYears();
  }
}
