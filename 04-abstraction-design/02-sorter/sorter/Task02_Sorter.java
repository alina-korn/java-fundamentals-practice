package sorter;

public class Task02_Sorter {
    public static void main(String[] args) {
        Sorter sorter = new Sorter();
        int[] numbers = {5, 2, 8, 1, 3};

        sorter.sort(numbers, "bubble");
        sorter.sort(numbers, "merge");
        sorter.sort(numbers, "quick");

        try {
            sorter.sort(numbers, "heap");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
