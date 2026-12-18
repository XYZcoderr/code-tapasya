# Complete Explanation — The Ceramic Tile Cutting Optimizer

## 1. Translate the physical requirement into mathematics

A valid square tile side must be a positive integer that divides both measured dimensions exactly. In other words, it must be a common divisor of A and B.

The workshop wants the largest possible valid tile side. That is exactly the definition of the greatest common divisor.

## 2. Why not try every possible tile size?

A direct approach might test every integer from 1 through min(A, B) and keep the largest value that divides both. That is correct, but it may perform a very large number of checks.

Euclid's algorithm solves the greatest-common-divisor problem in logarithmic time by repeatedly replacing the pair with a smaller pair that has the same greatest common divisor.

## 3. The invariant behind Euclid's algorithm

For A = qB + r, a number divides A and B exactly when it divides B and r. Therefore:

```text
gcd(A, B) = gcd(B, A % B)
```

Euclid's algorithm returns G, the greatest positive integer dividing both A and B. Any square tile side length that cuts both measured dimensions into whole segments must be a common positive divisor of A and B. Since G is the greatest such divisor, no larger valid integer tile side exists. Because G divides both inputs, A / G and B / G are positive integers and represent the exact number of tile lengths along the respective dimensions. Therefore the output reports the largest valid tile side and the corresponding exact counts.

## 4. From the GCD to the tile counts

Once G is known:
- A / G gives the number of tile lengths along the first measured dimension.
- B / G gives the number of tile lengths along the second measured dimension.

These divisions are exact because G divides both original values.

## 5. Detailed dry run

## Trace: A = 84, B = 60

Euclid's algorithm:

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 84 | 60 | — | (84, 60) |
| 1 | 84 | 60 | 24 | (60, 24) |
| 2 | 60 | 24 | 12 | (24, 12) |
| 3 | 24 | 12 | 0 | (12, 0) |

The GCD is 12.

Now use the original dimensions:
- Tiles along A = 84 / 12 = 7.
- Tiles along B = 60 / 12 = 5.

The program prints:

```text
12 7 5
```

## Trace: A = 17, B = 29

The Euclidean transformations eventually produce (1, 0), so G = 1. The tile counts are 17 / 1 = 17 and 29 / 1 = 29. The output is `1 17 29`.

## Trace: A = 25, B = 25

The first remainder is zero, so G = 25. Each original dimension divided by 25 gives one tile length. The output is `25 1 1`.


## 6. Java implementation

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

## 7. Why the original inputs are saved

Euclid's algorithm modifies the working pair until it reaches (G, 0). The final value is not the original A or B. Saving the original dimensions ensures that the later tile-count calculations use the actual panel measurements.

## 8. Common mistakes

- The greatest common divisor is the largest common tile side, not the number of tiles.
- Divide each original dimension by G to obtain the number of tile lengths along that dimension.
- Do not use floating-point division; all divisions are exact integer divisions because G divides both values.
- Do not calculate A × B; it is unnecessary and could overflow a 32-bit integer.
- If the inputs are coprime, G = 1. This is valid even though the resulting tile size may be very small.
- Keep the output order exactly as specified: G, A / G, B / G.

## 9. Complexity

Time: O(log(min(A, B))) to compute the greatest common divisor, followed by O(1) arithmetic. Space: O(1).

## 10. Transferable lessons

1. Recognize optimization requirements that are really mathematical definitions.
2. Compute a reusable mathematical result once, then apply it to multiple outputs.
3. Preserve original input when an algorithm mutates working variables.
4. Keep calculations in integer arithmetic when the problem guarantees exact divisibility.
5. Avoid unnecessary multiplication that can overflow.
