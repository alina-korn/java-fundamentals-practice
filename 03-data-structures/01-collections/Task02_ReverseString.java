/**
 * ДЗ по теме «Структуры данных»
 * Раздел: Задачи на структуры данных
 * Задача: Строки (Strings)
 *
 * Создать функцию, которая принимает строку и возвращает её в обратном порядке.
 *
 * TODO: Написать решение самостоятельно.
 */
public class Task02_ReverseString {

    public static String reverseString(String text) {
        if (text == null) {
            return null;
        }

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        return reversed;
    }

    public static void main(String[] args) {
        String text = "Java";

        System.out.println("Исходная строка: " + text);
        System.out.println("Перевёрнутая строка: " + reverseString(text));
    }
}

/**
 * готовая функция reverse()
public static String reverseString(String text) {
    if (text == null) return null;
    return new StringBuilder(text).reverse().toString();
}
*/

/**
 *  Через StringBuilder
public static String reverseString(String text) {
    if (text == null) return null;

    // Создаем изменяемую строку и сразу даем ей нужный размер
    StringBuilder sb = new StringBuilder(text.length());

    for (int i = text.length() - 1; i >= 0; i--) {
        sb.append(text.charAt(i)); // Добавляем символы
    }

    return sb.toString(); // Превращаем обратно в обычную строку
}
*/