package service;

import exceptions.*;

public class OrderService {

    // Find Order
    public void findOrder(int orderId) throws OrderNotFoundException {

        if (orderId != 101) {
            throw new OrderNotFoundException();
        }

        System.out.println("Order found successfully.");
    }

    // Cancel Order
    public void cancelOrder(boolean alreadyCancelled)
            throws OrderAlreadyCancelledException {

        if (alreadyCancelled) {
            throw new OrderAlreadyCancelledException();
        }

        System.out.println("Order cancelled successfully.");
    }

    // Return Order
    public void returnOrder(boolean eligible)
            throws OrderNotEligibleException {

        if (!eligible) {
            throw new OrderNotEligibleException();
        }

        System.out.println("Return request accepted.");
    }

    // Buy Product
    public void buyProduct(int productId, int requestedQty, int availableQty)
            throws ProductNotFoundException, OutOfStockException {

        if (productId != 1) {
            throw new ProductNotFoundException();
        }

        if (requestedQty > availableQty) {
            throw new OutOfStockException(productId, requestedQty, availableQty);
        }

        System.out.println("Product purchased successfully.");
    }

    // Update Price
    public void updatePrice(double oldPrice, double newPrice)
            throws PriceChangedException {

        if (oldPrice != newPrice) {
            throw new PriceChangedException(oldPrice, newPrice);
        }

        System.out.println("Price is unchanged.");
    }

    // Make Payment
    public void makePayment(boolean paymentSuccess)
            throws PaymentDeclinedException {

        if (!paymentSuccess) {
            throw new PaymentDeclinedException("Bank declined the transaction.");
        }

        System.out.println("Payment successful.");
    }

    // Check Credit
    public void checkCredit(double required, double available)
            throws InsufficientCreditException {

        if (available < required) {
            throw new InsufficientCreditException(required, available);
        }

        System.out.println("Sufficient credit available.");
    }

    // Payment Gateway
    public void connectGateway(boolean gatewayAvailable) {

        if (!gatewayAvailable) {
            throw new PaymentGatewayException("Payment Gateway is currently unavailable.");
        }

        System.out.println("Connected to Payment Gateway.");
    }
}