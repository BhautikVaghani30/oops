package Inheritance.Question_4.src.external;

import Inheritance.Question_4.src.company.Employee;

public class Developer extends Employee {
  public void accessMembersFromDeveloper() {
    // System.out.println(employeeId); // Does not compile: private in Employee.
    // System.out.println(name); // Does not compile: package-private, different package.
    System.out.println(this.salary); // Protected access through this is allowed.
    System.out.println(department); // Public access is allowed.

    // privateMethod(); // Does not compile: private in Employee.
    // defaultMethod(); // Does not compile: package-private, different package.
    protectedMethod();
    publicMethod();
  }

  public void testProtectedReferenceRules() {
    Employee emp = new Employee();
    Developer dev = new Developer();
    Employee ref = new Developer();

    System.out.println(this.salary); // A: Compiles; this is a Developer.
    System.out.println(super.salary); // B: Compiles; protected superclass member.

//     System.out.println(emp.salary); // C: Does not compile; reference type is Employee.
    System.out.println(dev.salary); // D: Compiles; reference type is Developer.
//     System.out.println(ref.salary); // E: Does not compile; reference type is Employee.
  }
}
