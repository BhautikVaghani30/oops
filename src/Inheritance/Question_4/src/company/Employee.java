package Inheritance.Question_4.src.company;

public class Employee {
  private int employeeId = 101;
  String name = "Bhautik";
  protected double salary = 50000;
  public String department = "IT";

  private void privateMethod() {
    System.out.println("Employee.privateMethod");
  }

  void defaultMethod() {
    System.out.println("Employee.defaultMethod");
  }

  protected void protectedMethod() {
    System.out.println("Employee.protectedMethod");
  }

  public void publicMethod() {
    System.out.println("Employee.publicMethod");
  }

  public void accessMembersFromEmployee() {
    System.out.println(employeeId);
    System.out.println(name);
    System.out.println(salary);
    System.out.println(department);

    privateMethod();
    defaultMethod();
    protectedMethod();
    publicMethod();
  }
}
