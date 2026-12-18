package Encapsulation.Question_2.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Employee {

  private final int id;
  private final String name;
  private final Address address;
  private final List<String> skills;

  public Address getAddress() {
    return new Address(address);
  }

  public List<String> getSkills() {
    return new ArrayList<>(skills);
  }

  public String getName() {
    return name;
  }

  public int getId() {
    return id;
  }

  public Employee(int id, String name, Address address, List<String> skills) {
    validateEmployeeDetails(skills, address, name, id);
    this.skills = new ArrayList<>(skills);
    this.address = new Address(address);
    this.name = name;
    this.id = id;
  }

  private void validateEmployeeDetails(List<String> skills, Address address, String name, int id) {
    if (id <= 0) throw new IllegalArgumentException("ID must be greater than zero");
    if (Objects.isNull(name) || name.isBlank()) throw new IllegalArgumentException("Invalid Name");
    if (skills == null) throw new IllegalArgumentException("Skills cannot be null");
    if (skills.stream().anyMatch(s -> s == null || s.isBlank())) {
      throw new IllegalArgumentException("Skills cannot contain null or blank elements");
    }
    if (address == null) throw new IllegalArgumentException("address cannot be null");
  }

  @Override
  public String toString() {
    return "Employee{"
        + "id="
        + id
        + ", name='"
        + name
        + '\''
        + ", address="
        + address
        + ", skills="
        + skills
        + '}';
  }
}
