package exceptions;

public class OrderException extends EcommerceException {

    public OrderException(String errorCode, String message) {
        super(errorCode, message);
    }
}