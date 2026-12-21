package Abstraction.Question_5.src.Service;

import Abstraction.Question_5.src.Interface.ReportGenerator;

public class CSVReport implements ReportGenerator {
  @Override
  public String generateReport(String data) {
    validateData(data);
    isValidFormat(data);
    return "Success";
  }
}
