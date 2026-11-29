import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mass = scanner.nextInt();
        int charge;

        if (mass <= 10) {
            charge = 12;
        } else if (mass <= 50) {
            charge = 30;
        } else {
            charge = 65;
        }

        System.out.println(charge);

        scanner.close();
    }
}
