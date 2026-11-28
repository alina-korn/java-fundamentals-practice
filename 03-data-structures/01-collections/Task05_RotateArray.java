import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * ДЗ по теме «Структуры данных»
 * Раздел: Задачи на структуры данных
 * Задача: Очереди (Queues)
 *
 * Разработать метод, который использует очередь для ротации
 * элементов массива вправо на n позиций.
 * (Повернуть элементы массива вправо на n позиций с помощью очереди)
 *
 * TODO: Написать решение самостоятельно.
 */
public class Task05_RotateArray {
    public static int[] rotateRight(int[] numbers, int n) {
        // 0. Защита от пустого массива
        if (numbers.length == 0) {
            return new int[0];
        }

        Queue<Integer> queue = new ArrayDeque<>();

        // 1. Переносим все элементы массива в очередь
        for (int num : numbers) {
            queue.offer(num);
        }

        // 2. Вычисляем, сколько раз нужно сделать сдвиг ВЛЕВО
        int shiftsLeft = (numbers.length - (n % numbers.length)) % numbers.length;

        // 3. Выполняем сдвиги очереди
        for (int i = 0; i < shiftsLeft; i++) {
            queue.offer(queue.poll());
        }

        // 4. Переносим элементы из очереди обратно в массив
        int[] result = new int[numbers.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = queue.poll();
        }

        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Исходный массив: " + Arrays.toString(numbers));

        // Тестируем разные сдвиги
        System.out.println("Сдвиг на 2: " + Arrays.toString(rotateRight(numbers, 2))); // [4, 5, 1, 2, 3]
        System.out.println("Сдвиг на 1: " + Arrays.toString(rotateRight(numbers, 1))); // [5, 1, 2, 3, 4]
        System.out.println("Сдвиг на 5: " + Arrays.toString(rotateRight(numbers, 5))); // [1, 2, 3, 4, 5]
        System.out.println("Сдвиг на 7: " + Arrays.toString(rotateRight(numbers, 7))); // [4, 5, 1, 2, 3]

        // Проверка пустого массива
        System.out.println("Пустой массив: " + Arrays.toString(rotateRight(new int[]{}, 2))); // []
    }
}