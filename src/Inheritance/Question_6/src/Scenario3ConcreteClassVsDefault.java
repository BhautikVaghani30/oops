package Inheritance.Question_6.src;

class Scenario3A {
  public void display() {
    System.out.println("A");
  }
}

interface Scenario3B {
  default void display() {
    System.out.println("B");
  }
}

class Scenario3C extends Scenario3A implements Scenario3B {}

public class Scenario3ConcreteClassVsDefault {
  public static void main(String[] args) {
    new Scenario3C().display(); // Prints A: the class method wins.
  }
}
