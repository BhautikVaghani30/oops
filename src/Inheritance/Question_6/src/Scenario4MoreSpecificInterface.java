package Inheritance.Question_6.src;

interface Scenario4A {
  default void display() {
    System.out.println("A");
  }
}

interface Scenario4B extends Scenario4A {
  @Override
  default void display() {
    System.out.println("B");
  }
}

class Scenario4C implements Scenario4A, Scenario4B {}

public class Scenario4MoreSpecificInterface {
  public static void main(String[] args) {
    new Scenario4C().display(); // Prints B: Scenario4B is more specific.
  }
}
