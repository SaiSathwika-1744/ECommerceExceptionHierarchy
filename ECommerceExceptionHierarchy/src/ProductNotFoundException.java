package exceptions;

public class ProductNotFoundException extends ProductException {

    public ProductNotFoundException() {
        super("PROD-001", "Product not found.");
    }
}