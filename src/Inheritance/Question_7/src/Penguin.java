package Inheritance.Question_7.src;

public class Penguin extends Bird implements Swimmable {
  public Penguin(String name, int age) {
    super(name, age);
  }

  @Override
  public void swim() {
    System.out.println(getName() + " dives through the water.");
  }
}
