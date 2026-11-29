package sorter;

/** Запускает алгоритм, который выбрала фабрика. */
public class Sorter {
    public void sort(int[] array, String algorithm) {
        SortAlgorithm chosen = SortAlgorithmFactory.create(algorithm);
        chosen.sort(array);
    }
}
