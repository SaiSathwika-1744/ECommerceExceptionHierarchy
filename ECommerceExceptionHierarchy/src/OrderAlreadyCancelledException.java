package exceptions;

public class OrderAlreadyCancelledException extends OrderException {

    public OrderAlreadyCancelledException() {
        super("ORD-002", "Order already cancelled.");
    }
}