package exceptions;

public class InsufficientCreditException extends PaymentException {

    private double required;
    private double available;

    public InsufficientCreditException(double required, double available) {

        super("PAY-002", "Insufficient Credit.");

        this.required = required;
        this.available = available;
    }

    public double getRequired() {
        return required;
    }

    public double getAvailable() {
        return available;
    }
}