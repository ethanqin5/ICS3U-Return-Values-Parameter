public class Main {
    public static int calculateArea(int length, int width) {
        return length * width;
    }

    public static int calculatePerimeter(int length, int width) {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        System.out.println("Area: " + calculateArea(5, 4));
        System.out.println("Perimeter: " + calculatePerimeter(5, 4));
    }
}