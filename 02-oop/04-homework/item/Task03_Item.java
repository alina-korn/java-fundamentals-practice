package item;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 Создайте класс Item, который будет представлять товар.
 Класс должен содержать:

 Поля:
 - Название товара (name).
 - Цена товара (price).
 - Количество на складе (quantity).

 Методы:
 - sell(int amount): уменьшает количество на складе на заданное значение, если достаточно товара.
 - restock(int amount): добавляет указанное количество на склад.
 - getInfo(): возвращает строку с информацией о товаре.

 */
public class Task03_Item {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            // Создаём товар: 100 кг апельсинов
            Item orange = new Item("Апельсины", 120.50, 100);

            System.out.println("Добро пожаловать в систему склада!");
            System.out.println("Текущее состояние: " + orange.getInfo());

            // Продажа товара
            System.out.print("\nСколько кг апельсинов продано? ");
            int sellAmount = readInt(sc);

            try {
                orange.sell(sellAmount);
                System.out.println(
                        "Успешно продано " + sellAmount + " кг."
                );
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println("Остаток: " + orange.getInfo());

            // Пополнение склада
            System.out.print("\nСколько кг апельсинов добавить на склад? ");
            int restockAmount = readInt(sc);

            try {
                orange.restock(restockAmount);
                System.out.println(
                        "Успешно добавлено " + restockAmount + " кг."
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println(
                    "Итоговое состояние: " + orange.getInfo()
            );
        }
    }

    // Безопасный ввод целых чисел
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите целое число: ");
                sc.nextLine();
            }
        }
    }
}
