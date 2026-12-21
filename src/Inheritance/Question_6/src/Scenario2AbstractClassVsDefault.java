package Inheritance.Question_6.src;

abstract class Scenario2A {
  public abstract void display();
}

interface Scenario2B {
  default void display() {
    System.out.println("B default");
  }
}

// Does not compile without a display() implementation:
// class InvalidScenario2C extends Scenario2A implements Scenario2B {}
//
// The abstract class declaration takes precedence; the default method does not
// fulfill the abstract superclass method.
class Scenario2C extends Scenario2A implements Scenario2B {
  @Override
  public void display() {
    Scenario2B.super.display();
  }
}

public class Scenario2AbstractClassVsDefault {
  public static void main(String[] args) {
    new Scenario2C().display();
  }
}
