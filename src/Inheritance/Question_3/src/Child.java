package Inheritance.Question_3.src;

class Child extends Parent {

  String name = "Child";
  int salary = 50000;

  @Override
  public void display() {
    System.out.println(name + " earns " + salary);
  }

  @Override
  public int getSalary() {
    return salary;
  }

  public void compareFieldsAndMethods() {
    System.out.println(this.salary);
    System.out.println(super.salary);

    this.display();
    super.display();
  }
}
