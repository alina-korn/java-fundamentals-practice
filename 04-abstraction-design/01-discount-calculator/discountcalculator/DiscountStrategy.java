package discountcalculator;

/** Общий контракт для способов расчета скидки. */
public interface DiscountStrategy {
    double calculate(double amount);
}
