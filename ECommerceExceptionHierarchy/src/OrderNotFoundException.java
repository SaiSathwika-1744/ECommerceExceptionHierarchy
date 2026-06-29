package exceptions;

public class OrderNotFoundException extends OrderException {

    public OrderNotFoundException() {
        super("ORD-001", "Order not found.");
    }
}