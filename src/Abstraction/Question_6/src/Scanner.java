package Abstraction.Question_6.src;

public interface Scanner extends Device {
  default void start() {
    System.out.println("start scanner");
  }

  void scan();
}
