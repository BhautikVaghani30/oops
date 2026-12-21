package Inheritance.Question_2.src;

public class Child extends Parent {
  private static final String STATIC_INITIALIZATION = initializeStaticVariable();

  static {
    System.out.println("[Child] static initialization block");
  }

  private String instanceInitialization = initializeInstanceVariable();

  {
    System.out.println("[Child] instance initialization block");
  }

  public Child() {
    super();
    instanceInitialization = "default Child value";
    System.out.println("[Child] default constructor");
  }

  public Child(String instanceInitialization) {
    super(instanceInitialization);
    this.instanceInitialization = instanceInitialization;
    System.out.println("[Child] parameterized constructor");
  }

  private static String initializeStaticVariable() {
    System.out.println("[Child] static variable initialization");
    return "Child static value";
  }

  private String initializeInstanceVariable() {
    System.out.println("[Child] instance variable initialization");
    return "Child instance value";
  }
}
