public class Main {
    public static int findMax(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println(findMax(15, 27));
    }
}