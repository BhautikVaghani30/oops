package Abstraction.Question_6.src;

public class SmartPrinter implements Printer, Scanner {

  @Override
  public void scan() {
    System.out.println("print scanner");
  }

  @Override
  public void start() {
    Printer.super.start();
    Scanner.super.start();
  }

  @Override
  public void print() {
    System.out.println("print printer");
  }



  static void main() {
    SmartPrinter sp = new SmartPrinter();
    sp.start();
    sp.scan();
    sp.print();
    sp.shutdown();
  }
}
