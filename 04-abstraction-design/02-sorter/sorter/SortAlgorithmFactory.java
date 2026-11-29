package sorter;

/** Простая фабрика: создает объект алгоритма по его имени. */
public final class SortAlgorithmFactory {
    private SortAlgorithmFactory() {
        // Не создаем экземпляры класса с одним статическим методом.
    }

    public static SortAlgorithm create(String algorithm) {
        // Соответствует примеру ShapeFactory из теории курса.
        return switch (algorithm) {
            case "bubble" -> new BubbleSort();
            case "merge" -> new MergeSort();
            case "quick" -> new QuickSort();
            default -> throw new IllegalArgumentException(
                    "Unsupported sorting algorithm: " + algorithm);
        };
    }
}
