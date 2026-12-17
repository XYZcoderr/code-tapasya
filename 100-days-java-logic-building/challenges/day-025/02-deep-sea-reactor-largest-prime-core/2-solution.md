# Solution — The Deep-Sea Reactor's Largest Prime Core

## Approach

1. Read N into `remaining` and initialize `largestPrimeFactor` to 1.
2. Start candidate at 2.
3. While candidate ≤ remaining / candidate:
   - While remaining is divisible by candidate, assign largestPrimeFactor = candidate and divide remaining by candidate.
   - Increase candidate by 1.
4. If remaining > 1, it is a prime factor larger than every factor removed so far. Assign it to largestPrimeFactor.
5. Print largestPrimeFactor.

No factor collection is needed. The variable stores only the largest factor discovered so far.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int remaining = scanner.nextInt();

        int largestPrimeFactor = 1;
        int candidate = 2;

        while (candidate <= remaining / candidate) {
            while (remaining % candidate == 0) {
                largestPrimeFactor = candidate;
                remaining /= candidate;
            }
            candidate++;
        }

        if (remaining > 1) {
            largestPrimeFactor = remaining;
        }

        System.out.println(largestPrimeFactor);
    }
}
```

## Explanation of the implementation

The algorithm does not print or store every factor. It records the current candidate whenever that prime factor is removed. Since candidates are processed in increasing order, this variable always contains the largest prime factor found so far.

If a value greater than one remains after the loop, that leftover is prime and larger than every factor already removed, so it becomes the answer.

## Correctness proof

The trial candidates are processed in increasing order. Whenever a candidate divides remaining, it is prime: if it were composite, it would have a smaller prime divisor that would already have been processed and removed. Assigning it to largestPrimeFactor therefore records a genuine prime factor. Because candidates are processed in increasing order, the recorded value never decreases and is the largest among all factors removed so far.

When the loop ends, candidate² is greater than remaining. If remaining is greater than 1 and composite, it must have a factor at most its square root. That factor would have been a candidate no greater than the current boundary and would have been removed, a contradiction. Therefore remaining is prime. It is larger than every candidate already removed, so it is the largest prime factor of the original number. If remaining is 1, all prime factors were already removed and largestPrimeFactor contains the largest one. Thus the algorithm returns the largest prime factor in every allowed case.

## Complexity analysis

Time: O(√N) worst case using trial division. Space: O(1) auxiliary space. The algorithm stores only the current remainder, candidate, and largest factor.

## Common implementation pitfalls

- The question asks for the largest prime factor, not the largest factor or largest divisor.
- Do not assume the largest prime factor is the square root or the last divisor of the original input without removing repeated factors correctly.
- Divide repeatedly by a discovered candidate before moving to the next candidate.
- The remaining value greater than 1 at loop termination is prime and larger than all previously removed prime factors.
- Initialize the answer carefully. Since N ≥ 2, at least one prime factor exists; initializing to 1 is safe.
- Use `candidate <= remaining / candidate` to avoid multiplication overflow.
- Do not store the factorization; a single variable is sufficient to retain the largest prime factor.
- For a prime input, the loop finds no divisor and the leftover is the input itself.
