package Inheritance.Question_7.src;

public class Bird {
  private final String name;
  private final int age;

  public Bird(String name, int age) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Bird name must not be null or blank");
    }
    if (age < 0) {
      throw new IllegalArgumentException("Bird age must not be negative");
    }
    this.name = name;
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public void eat() {
    System.out.println(name + " is eating.");
  }

  public void sleep() {
    System.out.println(name + " is sleeping.");
  }
}
