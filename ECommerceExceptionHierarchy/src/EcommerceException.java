package exceptions;

public class EcommerceException extends Exception {

    private String errorCode;

    public EcommerceException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}