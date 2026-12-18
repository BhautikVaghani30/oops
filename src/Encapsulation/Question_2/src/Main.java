package Encapsulation.Question_2.src;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    Address address = new Address("London", "HA8 0AB", "UK");
    List<String> skills = new ArrayList<>();
    skills.add("Java");
    skills.add("Spring Boot");

    Employee employee = new Employee(101, "Bhautik", address, skills);
    check(employee.getId() == 101 && employee.getName().equals("Bhautik"));

    expectIllegalArgument(() -> new Employee(-1, "Bhautik", address, skills));
    expectIllegalArgument(() -> new Employee(101, "  ", address, skills));
    expectIllegalArgument(() -> new Employee(101, "Bhautik", null, skills));
    expectIllegalArgument(() -> new Employee(101, "Bhautik", address, null));

    check(new Employee(102, "Bhautik", address, List.of()).getSkills().isEmpty());
    expectIllegalArgument(() -> new Employee(101, "Bhautik", address, Arrays.asList("Java", null)));
    expectIllegalArgument(() -> new Employee(101, "Bhautik", address, List.of(" ")));

    skills.add("Python");
    check(employee.getSkills().equals(List.of("Java", "Spring Boot")));
    employee.getSkills().clear();
    check(employee.getSkills().equals(List.of("Java", "Spring Boot")));

    address.setCity("Manchester");
    check(employee.getAddress().getCity().equals("London"));
    employee.getAddress().setCity("Birmingham");
    check(employee.getAddress().getCity().equals("London"));

    check(Modifier.isFinal(Employee.class.getModifiers()));
    check(
        employee.getAddress().getCity().equals("London")
            && employee.getAddress().getPostCode().equals("HA8 0AB")
            && employee.getAddress().getCountry().equals("UK")
            && employee.getSkills().equals(List.of("Java", "Spring Boot")));

    System.out.println("All 14 checks passed.");
    System.out.println(employee);
  }

  private static void expectIllegalArgument(Runnable action) {
    try {
      action.run();
    } catch (IllegalArgumentException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalArgumentException");
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Check failed");
    }
  }
}
