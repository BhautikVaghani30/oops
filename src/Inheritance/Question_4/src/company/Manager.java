package Inheritance.Question_4.src.company;

public class Manager extends Employee {
  public void accessMembersFromManager() {
    // System.out.println(employeeId); // Does not compile: private in Employee.
    System.out.println(name); // Same package: package-private access is allowed.
    System.out.println(salary); // Subclass: protected access is allowed.
    System.out.println(department); // Public access is allowed.

    // privateMethod(); // Does not compile: private in Employee.
    defaultMethod(); // Same package: package-private access is allowed.
    protectedMethod();
    publicMethod();
  }
}
