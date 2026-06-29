package exceptions;

public class PaymentGatewayException extends SystemException {

    public PaymentGatewayException(String message) {
        super(message);
    }
}