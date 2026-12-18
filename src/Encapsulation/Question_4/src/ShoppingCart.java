package Encapsulation.Question_4.src;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
  private String cartId;
  private final List<CartItem> cartItems;

  public ShoppingCart() {
    this.cartItems = new ArrayList<>();
  }

  public void addProduct(Product product, int quantity) {
    if (product == null) throw new IllegalArgumentException("product cannot be null");
    if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");

    for (CartItem cartItem : cartItems) {
      if (cartItem.getProduct().getProductId().equals(product.getProductId())) {
        cartItem.setQuantity(Math.addExact(cartItem.getQuantity(), quantity));
        return;
      }
    }

    this.cartItems.add(new CartItem(product, quantity));
  }

  public void removeProduct(String productId) {
    boolean removed =
        this.cartItems.removeIf(cartItem -> cartItem.getProduct().getProductId().equals(productId));
    if (!removed) {
      throw new IllegalArgumentException("Product not found in cart: " + productId);
    }
  }

  public void updateQuantity(String productId, int quantity) {
    if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
    for (CartItem item : cartItems) {
      if (item.getProduct().getProductId().equals(productId)) {
        item.setQuantity(quantity);
        return;
      }
    }
    throw new IllegalArgumentException("Product not found in cart: " + productId);
  }

  public List<CartItem> getItems() {
    List<CartItem> items = new ArrayList<>(cartItems.size());
    for (CartItem item : cartItems) {
      items.add(new CartItem(item.getProduct(), item.getQuantity()));
    }
    return items;
  }

  public double getTotalPrice() {
    double total = 0;
    for (CartItem item : cartItems) {
      total += item.getProduct().getPrice() * item.getQuantity();
    }
    return total;
  }

  public void clearCart() {
    this.cartItems.clear();
  }
}
