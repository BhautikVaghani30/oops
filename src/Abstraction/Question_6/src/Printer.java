package Abstraction.Question_6.src;

public interface Printer extends Device {
  default void start() {
    System.out.println("start sprinter");
  }
  @Override
  default void shutdown() {
      System.out.println("shutdown printer device");
  }

  void print();
}
