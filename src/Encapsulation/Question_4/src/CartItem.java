package Encapsulation.Question_4.src;

public class CartItem {
  private final Product product;
  private int quantity;

  public CartItem(Product product, int quantity) {
    if (product == null) throw new IllegalArgumentException("product cannot be null");
    if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
    this.product = product;
    this.quantity = quantity;
  }

  public void setQuantity(int quantity) {
    if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
    this.quantity = quantity;
  }

  public Product getProduct() {
    return product;
  }

  public int getQuantity() {
    return quantity;
  }
}
