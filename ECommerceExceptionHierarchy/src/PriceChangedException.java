package exceptions;

public class PriceChangedException extends ProductException {

    private double oldPrice;
    private double newPrice;

    public PriceChangedException(double oldPrice, double newPrice) {

        super("PROD-003", "Product price changed.");

        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
    }

    public double getOldPrice() {
        return oldPrice;
    }

    public double getNewPrice() {
        return newPrice;
    }
}