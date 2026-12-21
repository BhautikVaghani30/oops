package Abstraction.Question_6.src;

public interface Device {
  default void shutdown() {
    System.out.println("shutdown device");
  }
}
