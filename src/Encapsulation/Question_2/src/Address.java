package Encapsulation.Question_2.src;

public class Address {

  private String city;
  private String postCode;
  private String country;

  public Address() {}

  public Address(Address address) {
    this.city = address.city;
    this.postCode = address.postCode;
    this.country = address.country;
  }

  public Address(String city, String postCode, String country) {
    this.city = city;
    this.postCode = postCode;
    this.country = country;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public String getPostCode() {
    return postCode;
  }

  public void setPostCode(String postCode) {
    this.postCode = postCode;
  }

  @Override
  public String toString() {
    return "Address{"
        + "city='"
        + city
        + '\''
        + ", postCode='"
        + postCode
        + '\''
        + ", country='"
        + country
        + '\''
        + '}';
  }
}
