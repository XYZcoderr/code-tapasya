import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int p = scanner.nextInt();
        int q = scanner.nextInt();

        boolean found = false;

        for (int x = 1; x <= n - 2; x++) {
            for (int y = x + 1; y <= n - 1; y++) {
                int z = p - x - y;

                if (z <= y || z > n) {
                    continue;
                }

                int squareSum = x * x + y * y + z * z;

                if (squareSum == q) {
                    System.out.println(x + " " + y + " " + z);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No solution");
        }

        scanner.close();
    }
}
