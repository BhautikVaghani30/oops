package Inheritance.Question_7.src;

public class Main {
  public static void main(String[] args) {
    Sparrow sparrow = new Sparrow("Sparrow", 2);
    sparrow.fly();

    Penguin penguin = new Penguin("Penguin", 4);
    // penguin.fly(); // Compilation error: Penguin does not implement Flyable.
    penguin.swim();

    Duck duck = new Duck("Duck", 3);
    duck.fly();
    duck.swim();

    Ostrich ostrich = new Ostrich("Ostrich", 5);
    // ostrich.fly(); // Compilation error: Ostrich does not implement Flyable.
    ostrich.eat();
  }
}
