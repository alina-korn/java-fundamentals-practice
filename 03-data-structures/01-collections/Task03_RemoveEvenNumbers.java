import java.util.ArrayList;
import java.util.List;

/**
 * ДЗ по теме «Структуры данных»
 * Раздел: Задачи на структуры данных
 * Задача: Списки (Lists)
 *
 * Разработать метод, который принимает список целых чисел
 * и удаляет из него все четные числа.
 *
 */

public class Task03_RemoveEvenNumbers {

    public static void removeEvenNumbers(List<Integer> numbers) {
        numbers.removeIf(number -> number % 2 == 0);
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(
                List.of(1, 20, 22, 55, 5, 77, 6, 8)
        );

        System.out.println("До удаления: " + numbers);
        removeEvenNumbers(numbers);
        System.out.println("После удаления: " + numbers);
    }
}

/**
import java.util.ArrayList;
import java.util.Iterator;
public class Task03_RemoveEvenNumbers {

    public static void removeEvenNumbers(List<Integer> numbers) {
        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            int currentNumber = iterator.next();

            if (currentNumber % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(
                List.of(1, 20, 3, 55, 5, 77, 6, 8)
        );

        System.out.println("До удаления: " + numbers);
        removeEvenNumbers(numbers);
        System.out.println("После удаления: " + numbers);
    }
}

 * Ошибочное решение
public static void removeEvenNumbers(List<Integer> numbers) {
    for (int i = 0; i < numbers.size(); i++) {
        if (numbers.get(i) % 2 == 0) {
            numbers.remove(i); // Тут происходит беда
        }
    }
}
 **/