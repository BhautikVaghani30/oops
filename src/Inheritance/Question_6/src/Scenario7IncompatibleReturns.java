package Inheritance.Question_6.src;

interface Scenario7A {
  String getValue();
}

interface Scenario7B {
  Integer getValue();
}

public class Scenario7IncompatibleReturns {
  // This implementation cannot compile:
  //
  // class C implements Scenario7A, Scenario7B {
  //   public String getValue() { return "Java"; }
  // }
  //
  // String and Integer are unrelated return types. One method cannot satisfy
  // both interfaces, and Java cannot overload methods by return type alone.
  public static void main(String[] args) {
    System.out.println("C cannot implement both interfaces without changing the design.");
  }
}
