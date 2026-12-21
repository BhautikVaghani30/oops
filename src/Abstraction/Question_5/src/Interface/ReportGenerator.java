package Abstraction.Question_5.src.Interface;

import java.util.List;
import java.util.Optional;

public interface ReportGenerator {

  String generateReport(String data);

  default String exportReport(String data) {
    return "Rejected";
  }

  static List<String> getSupportedFormats() {
    return List.of("PDF", "PNG", "JPG", "JPE");
  }

  private static String normalizeFormat(String format) {
    return format.toUpperCase();
  }

  default void validateData(String data) {
    if (data == null || data.isBlank()) {
      throw new IllegalArgumentException("data is null or blank");
    }
    isValidFormat(data);
  }

  private static void isValidFormat(String format) {
    if (format == null || format.isBlank()) {
      throw new IllegalArgumentException("format is null or blank");
    }
    Optional.of(format)
        .map(ReportGenerator::normalizeFormat)
        .ifPresentOrElse(
            result -> {
              if (!getSupportedFormats().contains(result)) {
                throw new IllegalArgumentException("format is not supported");
              }
            },
            () -> {
              System.out.println("Invalid format: " + format);
            });
  }
}
