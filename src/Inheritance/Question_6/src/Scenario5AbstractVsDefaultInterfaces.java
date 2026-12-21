package Inheritance.Question_6.src;

interface Scenario5A {
  void display();
}

interface Scenario5B {
  default void display() {
    System.out.println("B default");
  }
}

// Does not compile without a display() implementation:
// class InvalidScenario5C implements Scenario5A, Scenario5B {}
//
// The unrelated abstract and default declarations conflict, so the class must
// resolve them explicitly.
class Scenario5C implements Scenario5A, Scenario5B {
  @Override
  public void display() {
//    Scenario5B.super.display();
  }
}

public class Scenario5AbstractVsDefaultInterfaces {
  public static void main(String[] args) {
    new Scenario5C().display();
  }
}
