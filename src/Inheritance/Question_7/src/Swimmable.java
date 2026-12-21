package Inheritance.Question_7.src;

public interface Swimmable {
  String getName();

  default void swim() {
    System.out.println(getName() + " is swimming.");
  }
}
