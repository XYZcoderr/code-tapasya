import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();
        int targetPerimeter = scanner.nextInt();

        boolean found = false;

        for (int c = 1; c <= limit; c++) {
            long cSquared = (long) c * c;

            for (int a = 1; a < c; a++) {
                long aSquared = (long) a * a;

                for (int b = a; b < c; b++) {
                    long sumOfSquares = aSquared + (long) b * b;

                    if (sumOfSquares == cSquared) {
                        int perimeter = a + b + c;

                        if (perimeter == targetPerimeter) {
                            System.out.println(a + " " + b + " " + c);
                            found = true;
                        }
                    }
                }
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        scanner.close();
    }
}
