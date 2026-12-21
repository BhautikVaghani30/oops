package Inheritance.Question_7.src;

public interface Flyable {
  String getName();

  default void fly() {
    System.out.println(getName() + " is flying.");
  }
}
