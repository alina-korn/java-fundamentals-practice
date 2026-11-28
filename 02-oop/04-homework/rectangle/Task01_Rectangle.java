package rectangle;
import java.util.Scanner;

/**
 * ДЗ по теме «Классы и ООП»
 * Задача 1: Класс для представления прямоугольника
 * Описание:
 * Создайте класс Rectangle, который будет представлять прямоугольник.
 * Класс должен содержать:
 * Два поля: ширина (width) и высота (height).
 * Конструктор для инициализации ширины и высоты.
 * Методы:
 * calculateArea(): возвращает площадь прямоугольника.
 * calculatePerimeter(): возвращает периметр прямоугольника.
 */


public class Task01_Rectangle {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Введите ширину прямоугольника: ");
            double width = sc.nextDouble();

            System.out.print("Введите высоту прямоугольника: ");
            double height = sc.nextDouble();

            try {
                Rectangle rect = new Rectangle(width, height);

                System.out.printf(
                        "Площадь: %.2f%n",
                        rect.calculateArea()
                );

                System.out.printf(
                        "Периметр: %.2f%n",
                        rect.calculatePerimeter()
                );

            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}