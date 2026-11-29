import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int units = scanner.nextInt();
        long bill;

        if (units <= 100) {
            bill = (long) units * 2;
        } else if (units <= 200) {
            bill = 200L + (long) (units - 100) * 3;
        } else {
            bill = 500L + (long) (units - 200) * 5;
        }

        System.out.println(bill);

        scanner.close();
    }
}
