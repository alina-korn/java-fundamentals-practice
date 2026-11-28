import java.util.ArrayDeque;
import java.util.Deque;
/**
 * ДЗ по теме «Структуры данных»
 * Раздел: Задачи на структуры данных
 * Задача: Стеки (Stacks)
 *
 * Написать функцию, использующую стек для проверки правильности
 * последовательности скобок в строке.
 * Например, "([]{})" является правильной,
 * а "([)]" — нет
 *
 * TODO: Написать решение самостоятельно.
 */
public class Task04_ValidBrackets {

    public static boolean isValid(String text) {
        // Если строка null или пустая — она считается правильной
        if (text == null) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);

            // 1: Если открывающая скобка — кладем в стек
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            }
            // 2 и 3: Если закрывающая скобка
            else if (current == ')' || current == ']' || current == '}') {
                // Если стек пуст, значит закрывать нечего — ошибка
                if (stack.isEmpty()) {
                    return false;
                }

                // Достаем верхнюю скобку
                char opening = stack.pop();

                // Проверяем пары
                if ((opening == '(' && current != ')') ||
                    (opening == '[' && current != ']') ||
                    (opening == '{' && current != '}')) {
                    return false;
                }
                // 3. Если это ЛЮБОЙ ДРУГОЙ символ (буква, цифра, пробел) — возвращаем false
                else {
                    return false;
                }
            }
        }

        // 4: В конце стек должен быть пуст
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("([]{})")); // true
        System.out.println(isValid("([)]"));   // false
        System.out.println(isValid("((()))")); // true
        System.out.println(isValid("((()"));   // false
        System.out.println(isValid("{}[]()")); // true
        System.out.println(isValid(""));       // true

        // Проверки с посторонними символами:
        System.out.println(isValid("a(b)c"));  // false
        System.out.println(isValid("( )"));    // false
        System.out.println(isValid("()1"));    // false
    }
}
