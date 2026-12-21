package Inheritance.Question_2.src;

public class Main {
  public static void main(String[] args) {
    System.out.println("=== Default constructor chain ===");
    new Child();

    System.out.println("=== Parameterized constructor chain ===");
    new Child("custom initialization value");
  }
}
