package Abstraction.Question_5.src.Interface;

import java.util.List;

public interface ReportGenerator {

    String generateReport(String data);

    String getFormat();

    default String exportReport(String data) {
        validateData(data);

        if (!isValidFormat(getFormat())) {
            throw new IllegalArgumentException("Unsupported format");
        }

        return generateReport(data);
    }

    static List<String> getSupportedFormats() {
        return List.of("PDF", "EXCEL", "CSV");
    }

    private void validateData(String data) {
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("Invalid report data");
        }
    }

    private static boolean isValidFormat(String format) {
        return getSupportedFormats().contains(format);
    }

    default String validatedData(String data) {
        validateData(data);
        return data;
    }
}