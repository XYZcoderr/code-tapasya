import java.util.Scanner;

/**
 * NovaCity GridCraft
 *
 * Demonstrates nested iteration, row-column relationships, boundary checks,
 * alternating patterns, numerical patterns, and vertical/horizontal symmetry.
 *
 * Input:
 *   1. rows and columns for the checkerboard
 *   2. size for a hollow square
 *   3. height for a centered pyramid and diamond
 *
 * This is a menu-free Phase 2 capstone: one predictable execution, no
 * collections, no methods requiring concepts beyond the phase, and no
 * user-defined data structures.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();
        int squareSize = scanner.nextInt();
        int height = scanner.nextInt();

        System.out.println("=== NOVACITY GRIDCRAFT ===");
        System.out.println("1. CHECKERBOARD");
        printCheckerboard(rows, columns);

        System.out.println("2. HOLLOW CITY BLOCK");
        printHollowSquare(squareSize);

        System.out.println("3. ROW NUMBER LADDER");
        printRowNumberLadder(height);

        System.out.println("4. CENTERED PYRAMID");
        printCenteredPyramid(height);

        System.out.println("5. DIAMOND");
        printDiamond(height);
    }

    /**
     * A cell alternates based on the parity of row + column.
     * Equal parity produces '#'; different parity produces '.'.
     */
    private static void printCheckerboard(int rows, int columns) {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if ((row + column) % 2 == 0) {
                    System.out.print("# ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    /**
     * A cell belongs to the boundary if it is in the first/last row
     * or the first/last column. All other cells form the empty interior.
     */
    private static void printHollowSquare(int size) {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                boolean boundary = row == 0 || row == size - 1
                        || column == 0 || column == size - 1;

                if (boundary) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Row r prints the number r exactly r times.
     */
    private static void printRowNumberLadder(int height) {
        for (int row = 1; row <= height; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print(row + " ");
            }
            System.out.println();
        }
    }

    /**
     * Leading spaces decrease as row increases; star count increases by 2.
     * This creates a centered pyramid.
     */
    private static void printCenteredPyramid(int height) {
        for (int row = 1; row <= height; row++) {
            for (int space = 1; space <= height - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * row - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /**
     * A diamond is an upper pyramid followed by a lower inverted pyramid.
     * The middle row is printed once, not duplicated.
     */
    private static void printDiamond(int height) {
        for (int row = 1; row <= height; row++) {
            printDiamondRow(height, row);
        }

        for (int row = height - 1; row >= 1; row--) {
            printDiamondRow(height, row);
        }
    }

    private static void printDiamondRow(int height, int row) {
        for (int space = 1; space <= height - row; space++) {
            System.out.print(" ");
        }
        for (int star = 1; star <= 2 * row - 1; star++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
