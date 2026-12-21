package Abstraction.Question_7.src;

import Abstraction.Question_7.src.Interface.FulfilmentOperation;
import Abstraction.Question_7.src.Interface.FulfilmentStatus;
import Abstraction.Question_7.src.impl.PICK;
import Abstraction.Question_7.src.impl.SDD;
import Abstraction.Question_7.src.impl.SHIP;

import java.math.BigDecimal;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class Main {
  public static void main(String[] args) {
    PICK pickupOrder = new PICK("ORD-001", "Alex", new BigDecimal("100.00"));
    SHIP shippedOrder = new SHIP("ORD-002", "Sam", new BigDecimal("100.00"));
    SDD sameDayOrder = new SDD("ORD-003", "Jordan", new BigDecimal("100.00"));

    check(pickupOrder.getTotalAmount().compareTo(new BigDecimal("100.00")) == 0);
    check(shippedOrder.getTotalAmount().compareTo(new BigDecimal("105.00")) == 0);
    check(sameDayOrder.getTotalAmount().compareTo(new BigDecimal("110.00")) == 0);
    check(pickupOrder.generatePickupCode().equals("PICK-ORD-001"));
    check(shippedOrder.trackDelivery().contains("ORD-002"));
    check(sameDayOrder.trackDelivery().contains("ORD-003"));
    check(sameDayOrder.scheduleDelivery().contains("ORD-003"));

    FulfilmentOperation order =
        new SHIP("ORD-004", "Taylor", new BigDecimal("100.00"));
    order.processOrder();
    check(order.getOrderStatus() == FulfilmentStatus.PROCESSING);
    order.completeOrder();
    check(order.getOrderStatus() == FulfilmentStatus.COMPLETED);
    expectIllegalState(order::cancelOrder);
    check(order.getOrderStatus() == FulfilmentStatus.COMPLETED);

    FulfilmentOperation cancelledOrder =
        new PICK("ORD-005", "Casey", new BigDecimal("100.00"));
    cancelledOrder.cancelOrder();
    check(cancelledOrder.getOrderStatus() == FulfilmentStatus.CANCELLED);

    verifyUnsupportedCapabilitiesDoNotCompile();
    System.out.println("All fulfilment scenarios passed.");
  }

  private static void verifyUnsupportedCapabilitiesDoNotCompile() {
    JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
    if (compiler == null) {
      throw new AssertionError("A JDK compiler is required to run this scenario");
    }

    String source =
        "import Abstraction.Question_7.src.impl.PICK;\n"
            + "import Abstraction.Question_7.src.impl.SHIP;\n"
            + "import Abstraction.Question_7.src.impl.SDD;\n"
            + "class UnsupportedCapabilityProbe {\n"
            + "  void check(PICK pick, SHIP ship, SDD sdd) {\n"
            + "    pick.trackDelivery();\n"
            + "    pick.scheduleDelivery();\n"
            + "    ship.generatePickupCode();\n"
            + "    ship.scheduleDelivery();\n"
            + "    sdd.generatePickupCode();\n"
            + "  }\n"
            + "}\n";
    SimpleJavaFileObject sourceFile =
        new SimpleJavaFileObject(URI.create("string:///UnsupportedCapabilityProbe.java"),
            SimpleJavaFileObject.Kind.SOURCE) {
          @Override
          public CharSequence getCharContent(boolean ignoreEncodingErrors) {
            return source;
          }
        };
    DiagnosticCollector<javax.tools.JavaFileObject> diagnostics = new DiagnosticCollector<>();
    Path outputDirectory;
    try {
      outputDirectory = Files.createTempDirectory("unsupported-fulfilment-capability");
      try (StandardJavaFileManager fileManager =
          compiler.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
        boolean compiled =
            Boolean.TRUE.equals(
                compiler.getTask(
                        null,
                        fileManager,
                        diagnostics,
                        List.of(
                            "-classpath",
                            System.getProperty("java.class.path"),
                            "-d",
                            outputDirectory.toString()),
                        null,
                        List.of(sourceFile))
                    .call());

        String errors =
            diagnostics.getDiagnostics().stream()
                .filter(diagnostic -> diagnostic.getKind() == Diagnostic.Kind.ERROR)
                .map(diagnostic -> diagnostic.getMessage(Locale.ROOT))
                .reduce("", (all, message) -> all + "\n" + message);
        check(!compiled);
        check(errors.contains("trackDelivery"));
        check(errors.contains("scheduleDelivery"));
        check(errors.contains("generatePickupCode"));
      } finally {
        Files.deleteIfExists(outputDirectory.resolve("UnsupportedCapabilityProbe.class"));
        Files.deleteIfExists(outputDirectory);
      }
    } catch (IOException exception) {
      throw new AssertionError("Could not verify unsupported capabilities", exception);
    }
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Fulfilment scenario failed");
    }
  }

  private static void expectIllegalState(Runnable action) {
    try {
      action.run();
    } catch (IllegalStateException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalStateException");
  }
}
