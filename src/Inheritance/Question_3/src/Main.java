package Inheritance.Question_3.src;

public class Main {
  public static void main(String[] args) {
    // Upcast: both variables refer to the same Child object.
//    Child childReference = new Child();
//    Parent parentReference = childReference;
//    System.out.println("Same object: " + (parentReference == childReference));
//
//    // Fields are selected by the reference type.
//    parentReference.salary = 60000; // Parent.salary field
//    childReference.salary = 80000;  // Child.salary field
//    System.out.println("Parent reference field: " + parentReference.salary);
//    System.out.println("Child reference field: " + childReference.salary);
//
//    // Overridden methods are selected by the actual object type (Child).
//    System.out.println("Parent reference method: " + parentReference.getSalary());
//    System.out.println("Child reference method: " + childReference.getSalary());

    // Scenario 4: Downcasting restores access to Child members.
    Parent parentRef = new Child();
    Child childRef = (Child) parentRef;
    System.out.println("Parent reference name: " + parentRef.name);
    System.out.println("Child reference name: " + childRef.name);

    // Scenario 5: Compare Child members with the hidden Parent members.
    childRef.compareFieldsAndMethods();

    // Scenario 6: Parent field access is static; getSalary() dispatches dynamically.
    parentRef.printSalary();
  }
}