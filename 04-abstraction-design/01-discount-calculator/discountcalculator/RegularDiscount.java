package discountcalculator;

public class RegularDiscount implements DiscountStrategy {
    private static final double RATE = 0.05;

    @Override
    public double calculate(double amount) {
        return amount * RATE;
    }
}
