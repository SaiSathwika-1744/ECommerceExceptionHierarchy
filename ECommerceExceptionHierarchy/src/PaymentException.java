package exceptions;

public class PaymentException extends EcommerceException {

    public PaymentException(String errorCode, String message) {
        super(errorCode, message);
    }
}