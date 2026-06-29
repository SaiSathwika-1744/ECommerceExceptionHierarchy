import service.OrderService;
import exceptions.*;

public class Main {

    public static void main(String[] args) {

        OrderService service = new OrderService();

        // Order Not Found
        try {
            service.findOrder(100);
        } catch (OrderNotFoundException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
        }

        // Order Already Cancelled
        try {
            service.cancelOrder(true);
        } catch (OrderAlreadyCancelledException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
        }

        // Order Not Eligible
        try {
            service.returnOrder(false);
        } catch (OrderNotEligibleException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
        }

        // Product Not Found
        try {
            service.buyProduct(10, 2, 5);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
        } catch (OutOfStockException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
            System.out.println("Requested : " + e.getRequestedQty());
            System.out.println("Available : " + e.getAvailableQty());
        }

        // Out Of Stock
        try {
            service.buyProduct(1, 10, 5);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
        } catch (OutOfStockException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
            System.out.println("Requested : " + e.getRequestedQty());
            System.out.println("Available : " + e.getAvailableQty());
        }

        // Price Changed
        try {
            service.updatePrice(1000, 1200);
        } catch (PriceChangedException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
            System.out.println("Old Price : " + e.getOldPrice());
            System.out.println("New Price : " + e.getNewPrice());
        }

        // Payment Declined
        try {
            service.makePayment(false);
        } catch (PaymentDeclinedException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
            System.out.println("Reason : " + e.getReason());
        }

        // Insufficient Credit
        try {
            service.checkCredit(5000, 3000);
        } catch (InsufficientCreditException e) {
            System.out.println(e.getErrorCode() + " : " + e.getMessage());
            System.out.println("Required : " + e.getRequired());
            System.out.println("Available : " + e.getAvailable());
        }

        // Payment Gateway Exception (Unchecked)
        try {
            service.connectGateway(false);
        } catch (PaymentGatewayException e) {
            System.out.println(e.getMessage());
        }

    }
}