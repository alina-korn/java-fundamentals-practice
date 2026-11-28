package discountcalculator;

import java.util.Map;

public class Task01_DiscountCalculator {

    public static void main(String[] args) {

        Map<String, DiscountStrategy> strategies = Map.of(
                "regular", new RegularDiscount(),
                "vip", new VipDiscount(),
                "employee", new EmployeeDiscount()
        );

        DiscountCalculator calculator =
                new DiscountCalculator(strategies);

        double amount = 1000.0;

        System.out.println("Обычный клиент: "
                + calculator.calculateDiscount("regular", amount));

        System.out.println("VIP-клиент: "
                + calculator.calculateDiscount("vip", amount));

        System.out.println("Сотрудник: "
                + calculator.calculateDiscount("employee", amount));

        System.out.println("Неизвестный клиент: "
                + calculator.calculateDiscount("guest", amount));
    }
}