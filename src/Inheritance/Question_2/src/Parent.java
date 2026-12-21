package Inheritance.Question_2.src;

public class Parent extends GrandParent {
  private static final String STATIC_INITIALIZATION = initializeStaticVariable();

  static {
    System.out.println("[Parent] static initialization block");
  }

  private String instanceInitialization = initializeInstanceVariable();

  {
    System.out.println("[Parent] instance initialization block");
  }

  public Parent() {
    super();
    instanceInitialization = "default Parent value";
    System.out.println("[Parent] default constructor");
  }

  public Parent(String instanceInitialization) {
    super(instanceInitialization);
    this.instanceInitialization = instanceInitialization;
    System.out.println("[Parent] parameterized constructor");
  }

  private static String initializeStaticVariable() {
    System.out.println("[Parent] static variable initialization");
    return "Parent static value";
  }

  private String initializeInstanceVariable() {
    System.out.println("[Parent] instance variable initialization");
    return "Parent instance value";
  }
}
