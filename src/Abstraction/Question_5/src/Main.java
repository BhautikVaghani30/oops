package Abstraction.Question_5.src;

import Abstraction.Question_5.src.Interface.ReportGenerator;
import Abstraction.Question_5.src.Service.CSVReport;
import Abstraction.Question_5.src.Service.ExcelReport;
import Abstraction.Question_5.src.Service.PDFReport;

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
    run("generate PDF report", Main::generatePdfReport);
    run("generate Excel report", Main::generateExcelReport);
    run("generate CSV report", Main::generateCsvReport);
    run("reject null or blank export data", Main::rejectInvalidExportData);
    run("override a default method", Main::overrideDefaultMethod);
    run("invoke an interface static method", Main::invokeStaticMethod);
    run("reject external access to a private interface method", Main::rejectPrivateMethodAccess);
    run("process reports through List<ReportGenerator>", Main::processReportsAsList);
    System.out.println("All 8 test scenarios passed.");
  }

  private static void generatePdfReport() {
    check("PDF Report: Quarterly sales".equals(new PDFReport().generateReport("Quarterly sales")));
  }

  private static void generateExcelReport() {
    check(
        "Excel Report: Quarterly sales"
            .equals(new ExcelReport().generateReport("Quarterly sales")));
  }

  private static void generateCsvReport() {
    check("CSV Report: Quarterly sales".equals(new CSVReport().generateReport("Quarterly sales")));
  }

  private static void rejectInvalidExportData() {
    List<ReportGenerator> reports = List.of(new PDFReport(), new ExcelReport(), new CSVReport());
    for (ReportGenerator report : reports) {
      expectIllegalArgument(() -> report.exportReport(null));
      expectIllegalArgument(() -> report.exportReport("  "));
    }
  }

  private static void overrideDefaultMethod() {
    check(
        "Excel Report: Quarterly sales".equals(new ExcelReport().exportReport("Quarterly sales")));
  }

  private static void invokeStaticMethod() {
    check(ReportGenerator.getSupportedFormats().containsAll(List.of("PDF", "EXCEL", "CSV")));
  }

  private static void rejectPrivateMethodAccess() {
    JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
    if (compiler == null) {
      throw new AssertionError("A JDK compiler is required to run this scenario");
    }

    String source =
        "import Abstraction.Question_5.src.Interface.ReportGenerator;\n"
            + "class PrivateMethodAccessProbe {\n"
            + "  void access(ReportGenerator report) { report.validateData(\"data\"); }\n"
            + "}\n";
    SimpleJavaFileObject sourceFile =
        new SimpleJavaFileObject(
            URI.create("string:///PrivateMethodAccessProbe.java"),
            SimpleJavaFileObject.Kind.SOURCE) {
          @Override
          public CharSequence getCharContent(boolean ignoreEncodingErrors) {
            return source;
          }
        };
    DiagnosticCollector<javax.tools.JavaFileObject> diagnostics = new DiagnosticCollector<>();
    Path outputDirectory;
    try {
      outputDirectory = Files.createTempDirectory("private-interface-method-test");
      try (StandardJavaFileManager fileManager =
          compiler.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
        boolean compiled =
            Boolean.TRUE.equals(
                compiler
                    .getTask(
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

        boolean privateAccessError =
            diagnostics.getDiagnostics().stream()
                .filter(diagnostic -> diagnostic.getKind() == Diagnostic.Kind.ERROR)
                .map(diagnostic -> diagnostic.getMessage(Locale.ROOT))
                .anyMatch(message -> message.contains("validateData"));
        check(!compiled && privateAccessError);
      } finally {
        Files.deleteIfExists(outputDirectory.resolve("PrivateMethodAccessProbe.class"));
        Files.deleteIfExists(outputDirectory);
      }
    } catch (IOException exception) {
      throw new AssertionError("Could not verify private interface method access", exception);
    }
  }

  private static void processReportsAsList() {
    List<ReportGenerator> reports = List.of(new PDFReport(), new ExcelReport(), new CSVReport());

    for (ReportGenerator report : reports) {
      String result = report.exportReport("Monthly sales: 5000");
      check(result.contains("Report: Monthly sales: 5000"));
      System.out.println(result);
    }
  }

  private static void run(String name, Runnable test) {
    test.run();
    System.out.println("PASS: " + name);
  }

  private static void check(boolean condition) {
    if (!condition) {
      throw new AssertionError("Test failed");
    }
  }

  private static void expectIllegalArgument(Runnable action) {
    try {
      action.run();
    } catch (IllegalArgumentException expected) {
      return;
    }
    throw new AssertionError("Expected IllegalArgumentException");
  }
}
