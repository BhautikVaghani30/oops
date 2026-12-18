package Encapsulation.Question_4.src;

import java.util.List;

public class Main {
  public static void main(String[] args) {
    ShoppingCart cart = new ShoppingCart();
    Product javaBook = new Product("BOOK-JAVA", "Java Book", 20);
    Product laptop = new Product("LAPTOP", "Laptop", 500);

    cart.addProduct(javaBook, 2);
    checkTotal(cart, 40);

    cart.addProduct(laptop, 1);
    checkTotal(cart, 540);

    cart.addProduct(javaBook, 1);
    checkTotal(cart, 560);

    cart.updateQuantity(javaBook.getProductId(), 5);
    checkTotal(cart, 600);

    cart.removeProduct(laptop.getProductId());
    checkTotal(cart, 100);

    expectIllegalArgument(() -> cart.addProduct(javaBook, -1));
    expectIllegalArgument(() -> cart.updateQuantity(javaBook.getProductId(), 0));
    expectIllegalArgument(() -> cart.removeProduct("MISSING"));
    expectIllegalArgument(() -> cart.addProduct(null, 1));

    List<CartItem> returnedItems = cart.getItems();
    returnedItems.clear();
    checkTotal(cart, 100);

    cart.getItems().get(0).setQuantity(99);
    checkTotal(cart, 100);

    cart.clearCart();
    check(cart.getItems().isEmpty() && cart.getTotalPrice() == 0);

    System.out.println("All 12 checks passed.");
  }

  private static void checkTotal(ShoppingCart cart, double expected) {
    check(Double.compare(cart.getTotalPrice(), expected) == 0);
  }

  private static void expectIllegalArgument(Runnable operation) {
    try {
      operation.run();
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
