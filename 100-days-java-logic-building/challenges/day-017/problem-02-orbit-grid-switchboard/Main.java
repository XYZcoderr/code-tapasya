import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= columns; column++) {
                if ((row + column) % 2 == 0) {
                    System.out.print("A");
                } else {
                    System.out.print("S");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
