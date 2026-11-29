import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int strength = scanner.nextInt();

        if (strength < 30) {
            System.out.println("WEAK");
        } else if (strength <= 70) {
            System.out.println("STABLE");
        } else {
            System.out.println("STRONG");
        }

        scanner.close();
    }
}
