
package item;

public class Item {

    private final String name;
    private final double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название товара не может быть пустым."
            );
        }

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Цена не может быть отрицательной: " + price
            );
        }

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Количество на складе не может быть отрицательным: " + quantity
            );
        }

        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Продажа товара
    public void sell(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Количество для продажи должно быть больше нуля."
            );
        }

        if (amount > quantity) {
            throw new IllegalStateException(
                    "Недостаточно товара! На складе осталось: " + quantity
            );
        }

        quantity -= amount;
    }

    // Пополнение склада
    public void restock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Количество для пополнения должно быть больше нуля."
            );
        }

        quantity += amount;
    }

    // Информация о товаре
    public String getInfo() {
        return String.format(
                "Товар: %s | Цена: %.2f | На складе: %d шт.",
                name, price, quantity
        );
    }
}

