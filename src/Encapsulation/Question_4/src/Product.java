package Encapsulation.Question_4.src;

public final class Product {
  private final String productId;
  private final String productName;
  private double price = 0.0;

  public Product(String productId, String productName, double price) {
    if (productId == null || productId.isBlank() || productName == null || productName.isBlank()) {
      throw new IllegalArgumentException("Product id and product name must be valid value");
    }
    if (price <= 0) throw new IllegalArgumentException("price must be positive");
    this.productId = productId;
    this.productName = productName;
    this.price = price;
  }

  public String getProductId() {
    return productId;
  }

  public String getProductName() {
    return productName;
  }

  public double getPrice() {
    return price;
  }
}
