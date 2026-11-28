package discountcalculator;

import java.util.Map;

public class DiscountCalculator {

    private final Map<String, DiscountStrategy> strategies;
    public DiscountCalculator(Map<String, DiscountStrategy> strategies) {
        this.strategies = strategies;
    }
    public double calculateDiscount(String customerType, double amount) {

        DiscountStrategy strategy = strategies.get(customerType);
        if (strategy == null) {
            return 0;
        }
        return strategy.calculate(amount);
    }
}