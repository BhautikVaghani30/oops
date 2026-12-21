package Inheritance.Question_1.src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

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
    return payout.add(getLoyalty(payout));
  }

  @Override
  public void displayEmployeeDetails() {
    super.displayEmployeeDetails();
    System.out.println("Base monthly salary: " + monthlySalary.toPlainString());
    System.out.println("Bonus: " + bonus.toPlainString());
    System.out.println("Tax percentage: " + taxPercentage.toPlainString());
  }
}
