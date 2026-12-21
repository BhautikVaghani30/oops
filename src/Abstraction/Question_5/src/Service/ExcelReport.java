package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class ExcelReport implements ReportGenerator {
  @Override
  public String generateReport(String data) {
    validateData(data);
    isValidFormat(data);
    return "Success";
  }

  @Override
  public String exportReport(String data) {
    if (data == null || data.isBlank()) {
      return "Rejected";
    }
    validateData(data);
    isValidFormat(data);
    return "Success";
  }
}
