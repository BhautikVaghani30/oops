package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class PDFReport implements ReportGenerator {

  @Override
  public String getFormat() {
    return "PDF";
  }

  @Override
  public String generateReport(String data) {
    return "PDF Report: " + validatedData(data);
  }
}