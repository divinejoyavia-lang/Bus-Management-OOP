package additionalExpanded;

public class Payment  {

    private String paymentId;
    private double amount;
    private String paymentMethods;
    private String paymentStatus;

    public Payment(String paymentId, double amount, String paymentMethods, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethods = paymentMethods;
        this.paymentStatus = paymentStatus;
    }

    public Payment() {
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethods() {
        return paymentMethods;
    }

    public void setPaymentMethods(String paymentMethods) {
        this.paymentMethods = paymentMethods;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
                ", Amount: " + amount +
                ", Method: " + paymentMethods +
                ", Status: " + paymentStatus;
    }

    public void processPayment() {
        if (amount <= 0) {
            paymentStatus = "Failed";
            System.out.println("Invalid payment amount.");
        } else {
            paymentStatus = "Completed";
            System.out.println("Payment successful via " + paymentMethods);
        }
    }


}
