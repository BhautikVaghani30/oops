package Inheritance.Question_3.src;

class Parent {

  String name = "Parent";
  int salary = 30000;

  public void display() {
    System.out.println(name + " earns " + salary);
  }

  public int getSalary() {
    return salary;
  }

  public void printSalary() {
    System.out.println(salary);
    System.out.println(getSalary());
  }
}
