package rectangle;

public class Rectangle {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Ширина и высота должны быть положительными."
            );
        }

        this.width = width;
        this.height = height;
    }

    public double calculateArea() {
        return width * height;
    }

    public double calculatePerimeter() {
        return 2 * (width + height);
    }
}
