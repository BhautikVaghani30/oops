package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class ExcelReport implements ReportGenerator {
  @Override
  public String generateReport(String data) {
    validateData(data);
    return "Success";
  }

  @Override
  public String exportReport(String data) {
    validateData(data);
    return "Rejected";
  }
}
