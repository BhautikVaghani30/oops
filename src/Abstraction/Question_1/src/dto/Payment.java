package Abstraction.Question_1.src.dto;

public class Payment {
    public Payment(String paymentType) {
        this.paymentType = paymentType;
    }

    private String paymentType;

  public String getPaymentType() {
    return paymentType;
  }

  public void setPaymentType(String paymentType) {
    this.paymentType = paymentType;
  }
}
