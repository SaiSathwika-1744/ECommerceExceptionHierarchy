package exceptions;

public class ProductException extends EcommerceException {

    public ProductException(String errorCode, String message) {
        super(errorCode, message);
    }
}