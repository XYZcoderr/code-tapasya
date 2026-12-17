import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long first = scanner.nextLong();
        long second = scanner.nextLong();

        long a = first;
        long b = second;

        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }

        if (a == 1) {
            System.out.println("COPRIME");
        } else {
            System.out.println("NOT COPRIME");
        }
    }
}
