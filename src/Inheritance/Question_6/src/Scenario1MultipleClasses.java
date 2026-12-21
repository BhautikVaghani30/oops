package Inheritance.Question_6.src;

class Scenario1A {
  void displayA() {
    System.out.println("A");
  }
}

class Scenario1B {
  void displayB() {
    System.out.println("B");
  }
}

public class Scenario1MultipleClasses {
  public static void main(String[] args) {
    // Does not compile, even though A and B have different methods:
    // class C extends Scenario1A, Scenario1B {}
    //
    // A Java class may extend only one class. Multiple class inheritance could
    // create ambiguity about inherited state, constructors, and implementations.
    System.out.println("A class can extend only one class.");
  }
}
