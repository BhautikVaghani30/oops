package Inheritance.Question_2.src;

public class GrandParent {
  private static final String STATIC_INITIALIZATION = initializeStaticVariable();
  static final String companyName = "Google";
  static {
    System.out.println("[GrandParent] static initialization block");
  }

  private String instanceInitialization = initializeInstanceVariable();

  {
    System.out.println("[GrandParent] instance initialization block");
  }

  public GrandParent() {
    instanceInitialization = "default GrandParent value";
    System.out.println("[GrandParent] default constructor");
  }

  public GrandParent(String instanceInitialization) {
    this.instanceInitialization = instanceInitialization;
    System.out.println("[GrandParent] parameterized constructor");
  }

  private static String initializeStaticVariable() {
    System.out.println("[GrandParent] static variable initialization");
    return "GrandParent static value";
  }

  private String initializeInstanceVariable() {
    System.out.println("[GrandParent] instance variable initialization");
    return "GrandParent instance value";
  }
}
