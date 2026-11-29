package discountcalculator;

public class VipDiscount implements DiscountStrategy {
    private static final double RATE = 0.10;

    @Override
    public double calculate(double amount) {
        return amount * RATE;
    }
}
