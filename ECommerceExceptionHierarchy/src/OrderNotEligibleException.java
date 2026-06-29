package exceptions;

public class OrderNotEligibleException extends OrderException {

    public OrderNotEligibleException() {
        super("ORD-003", "Order not eligible for return/refund.");
    }
}