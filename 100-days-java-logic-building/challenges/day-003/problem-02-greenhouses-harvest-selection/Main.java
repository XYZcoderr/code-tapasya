import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int l = scanner.nextInt();
        int r = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        boolean found = false;

        for (int number = l; number <= r; number++) {
            if (number % a == 0 && number % b == 0) {
                if (found) {
                    System.out.print(" ");
                }

                System.out.print(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("NONE");
        } else {
            System.out.println();
        }

        scanner.close();
    }
}
