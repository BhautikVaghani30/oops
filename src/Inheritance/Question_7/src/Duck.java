package Inheritance.Question_7.src;

public class Duck extends Bird implements Flyable, Swimmable {
  public Duck(String name, int age) {
    super(name, age);
  }

  @Override
  public void fly() {
    System.out.println(getName() + " glides over the water.");
  }

  @Override
  public void swim() {
    System.out.println(getName() + " paddles across the water.");
  }
}
