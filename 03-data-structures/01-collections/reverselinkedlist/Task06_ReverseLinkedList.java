package reverselinkedlist;

public class Task06_ReverseLinkedList {

    // Метод для разворота списка. Принимает текущую "голову" (первый узел).
    // Возвращает новую "голову" (бывший последний узел).
    public static Node reverseList(Node head) {
        Node previous = null; // Изначально перед первым узлом ничего нет
        Node current = head;  // Начинаем с начала списка
        Node next = null;     // Временная переменная для сохранения следующего узла

        // Проходим по списку, пока не дойдем до конца (null)
        while (current != null) {
            // Шаг 1: Запоминаем следующий узел, чтобы не потерять его!
            next = current.next;

            // Шаг 2: Разворачиваем ссылку (текущий теперь указывает назад)
            current.next = previous;

            // Шаг 3: Двигаем "previous" вперед (теперь он указывает на текущий)
            previous = current;

            // Шаг 4: Двигаем "current" вперед (к следующему сохраненному узлу)
            current = next;
        }

        // В конце цикла "previous" указывает на бывший последний узел.
        // Теперь это новая голова списка.
        return previous;
    }

    // Вспомогательный метод для красивого вывода списка в консоль
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println(" -> null");
    }

    public static void main(String[] args) {
        // 1. Создаем узлы
        Node first = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);

        // 2. Связываем их: 1 -> 2 -> 3 -> 4 -> null
        first.next = second;
        second.next = third;
        third.next = fourth;

        System.out.println("Исходный список:");
        printList(first);

        // 3. Разворачиваем список (передаем голову)
        Node reversedHead = reverseList(first);

        System.out.println("Развернутый список:");
        printList(reversedHead);
    }
}