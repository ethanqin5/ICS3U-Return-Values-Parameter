public class Main {
    public static double calculateAverage(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        double avg = calculateAverage(80, 90, 100);
        System.out.println(avg);
    }
}