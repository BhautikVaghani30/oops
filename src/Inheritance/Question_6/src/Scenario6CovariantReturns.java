package Inheritance.Question_6.src;

interface Scenario6A {
  Number getValue();
}

interface Scenario6B {
  Integer getValue();
}

class Scenario6C implements Scenario6A, Scenario6B {
  @Override
  public Integer getValue() {
    return 100;
  }
}

public class Scenario6CovariantReturns {
  public static void main(String[] args) {
    System.out.println(new Scenario6C().getValue()); // Prints 100.
  }
}
