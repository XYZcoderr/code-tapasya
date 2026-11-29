import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();

        if (age < 13) {
            System.out.println("CHILD");
        } else if (age <= 19) {
            System.out.println("TEENAGER");
        } else if (age <= 59) {
            System.out.println("ADULT");
        } else {
            System.out.println("ELDER");
        }

        scanner.close();
    }
}
