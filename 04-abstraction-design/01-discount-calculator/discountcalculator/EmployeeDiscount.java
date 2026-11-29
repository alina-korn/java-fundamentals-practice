package discountcalculator;

public class EmployeeDiscount implements DiscountStrategy {
    private static final double RATE = 0.30;

    @Override
    public double calculate(double amount) {
        return amount * RATE;
    }
}
