# Solution — The Ceramic Tile Cutting Optimizer

## Approach

1. Read A and B.
2. Apply Euclid's algorithm to compute G = gcd(A, B).
3. Calculate tilesAlongA = A / G.
4. Calculate tilesAlongB = B / G.
5. Print G, tilesAlongA, and tilesAlongB separated by single spaces.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int originalA = a;
        int originalB = b;

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        int gcd = a;
        int tilesAlongA = originalA / gcd;
        int tilesAlongB = originalB / gcd;

        System.out.println(gcd + " " + tilesAlongA + " " + tilesAlongB);
    }
}
```

## Explanation of the implementation

The original dimensions are saved because Euclid's algorithm changes the working variables. After the loop, `a` contains the greatest common divisor. The program divides each original dimension by that value to obtain the exact tile counts.

## Correctness proof

Euclid's algorithm returns G, the greatest positive integer dividing both A and B. Any square tile side length that cuts both measured dimensions into whole segments must be a common positive divisor of A and B. Since G is the greatest such divisor, no larger valid integer tile side exists. Because G divides both inputs, A / G and B / G are positive integers and represent the exact number of tile lengths along the respective dimensions. Therefore the output reports the largest valid tile side and the corresponding exact counts.

## Complexity analysis

Time: O(log(min(A, B))) to compute the greatest common divisor, followed by O(1) arithmetic. Space: O(1).

## Common implementation pitfalls

- The greatest common divisor is the largest common tile side, not the number of tiles.
- Divide each original dimension by G to obtain the number of tile lengths along that dimension.
- Do not use floating-point division; all divisions are exact integer divisions because G divides both values.
- Do not calculate A × B; it is unnecessary and could overflow a 32-bit integer.
- If the inputs are coprime, G = 1. This is valid even though the resulting tile size may be very small.
- Keep the output order exactly as specified: G, A / G, B / G.
