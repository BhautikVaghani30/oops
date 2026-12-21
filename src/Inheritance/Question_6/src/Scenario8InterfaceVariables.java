package Inheritance.Question_6.src;

interface Scenario8A {
  int VALUE = 100;
}

interface Scenario8B {
  int VALUE = 200;
}

class Scenario8C implements Scenario8A, Scenario8B {
  public void display() {
    // System.out.println(VALUE); // Does not compile: VALUE is ambiguous.
    System.out.println(Scenario8A.VALUE);
    System.out.println(Scenario8B.VALUE);
  }
}

public class Scenario8InterfaceVariables {
  public static void main(String[] args) {
    new Scenario8C().display();
  }
}
