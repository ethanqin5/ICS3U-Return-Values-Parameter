public class Main {
    public static void printPower(int base, int exponent) {
        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        printPower(2, 4);
    }
}