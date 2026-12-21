package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class ExcelReport implements ReportGenerator {

  @Override
  public String getFormat() {
    return "EXCEL";
  }

  @Override
  public String generateReport(String data) {
    return "Excel Report: " + validatedData(data);
  }

  @Override
  public String exportReport(String data) {
    return ReportGenerator.super.exportReport(data);
  }
}