package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class CSVReport implements ReportGenerator {

  @Override
  public String getFormat() {
    return "CSV";
  }

  @Override
  public String generateReport(String data) {
    return "CSV Report: " + validatedData(data);
  }
}