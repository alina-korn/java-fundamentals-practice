/**
 * ДЗ по теме «Структуры данных»
 * Раздел: Задачи на структуры данных
 * Задача: Массивы (Arrays)
 * Написать метод, который принимает массив целых чисел и возвращает сумму всех элементов массива.
 *
 */
public class Task01_ArraySum {

    public static int sumArray(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 10, 350, 50, 5};

        System.out.println("Сумма элементов: " + sumArray(numbers));
    }
}