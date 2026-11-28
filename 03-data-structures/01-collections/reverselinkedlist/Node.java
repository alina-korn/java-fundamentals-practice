package reverselinkedlist;

public class Node {
    int value;   // Значение узла (число)
    Node next;   // Ссылка на следующий узел (может быть null, если это конец списка)

    // Конструктор
    public Node(int value) {
        this.value = value;
        this.next = null; // По умолчанию узел никуда не указывает
    }
}