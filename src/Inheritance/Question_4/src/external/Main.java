package Inheritance.Question_4.src.external;

import Inheritance.Question_4.src.company.Employee;
import Inheritance.Question_4.src.company.Manager;

public class Main {
  public static void main(String[] args) {
//    Employee employee = new Employee();
//    employee.accessMembersFromEmployee();
//    Employee employee = new Employee();
//    System.out.println(employee.salary);
//
    Manager manager = new Manager();
//    manager.accessMembersFromManager();
//
    Developer developer = new Developer();
    developer.accessMembersFromDeveloper();
    developer.testProtectedReferenceRules();
//
//    System.out.println(employee.department);
//    employee.publicMethod();

//     System.out.println(employee.employeeId); // Does not compile: private.
//     System.out.println(employee.name); // Does not compile: package-private, different package.
//     System.out.println(employee.salary); // Does not compile: protected; Main is not a subclass.
//     employee.privateMethod(); // Does not compile: private.
//     employee.defaultMethod(); // Does not compile: package-private, different package.
//     employee.protectedMethod(); // Does not compile: protected; Main is not a subclass.
  }
}
