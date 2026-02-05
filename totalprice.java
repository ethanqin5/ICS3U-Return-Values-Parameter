public class Main {
    public static double calculateTotalPrice(double price, int quantity) {
        return price * quantity;
    }

    public static void main(String[] args) {
        System.out.println(calculateTotalPrice(9.99, 3));
    }
}