package exceptions;

public class PaymentDeclinedException extends PaymentException {

    private String reason;

    public PaymentDeclinedException(String reason) {

        super("PAY-001", "Payment Declined.");

        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }
}