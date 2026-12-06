import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int sum = 0;

        for (int number = 1; number <= n; number++) {
            if (number > 1) {
                System.out.print(" ");
            }

            System.out.print(number);
            sum = sum + number;
        }

        System.out.println();
        System.out.println(sum);

        scanner.close();
    }
}
