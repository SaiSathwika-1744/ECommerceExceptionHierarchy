package exceptions;

public class OutOfStockException extends ProductException {

    private int productId;
    private int requestedQty;
    private int availableQty;

    public OutOfStockException(int productId, int requestedQty, int availableQty) {

        super("PROD-002", "Product is out of stock.");

        this.productId = productId;
        this.requestedQty = requestedQty;
        this.availableQty = availableQty;
    }

    public int getProductId() {
        return productId;
    }

    public int getRequestedQty() {
        return requestedQty;
    }

    public int getAvailableQty() {
        return availableQty;
    }
}