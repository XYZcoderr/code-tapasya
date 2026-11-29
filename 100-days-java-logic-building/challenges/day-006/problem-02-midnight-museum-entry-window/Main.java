import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int entryMinute = scanner.nextInt();
        int openingMinute = scanner.nextInt();
        int closingMinute = scanner.nextInt();

        if (entryMinute >= openingMinute && entryMinute < closingMinute) {
            System.out.println("ADMIT");
        } else {
            System.out.println("WAIT");
        }

        scanner.close();
    }
}
