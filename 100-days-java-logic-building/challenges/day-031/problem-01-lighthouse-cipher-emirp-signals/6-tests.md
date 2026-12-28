# Test Plan — The Lighthouse Cipher

## Test strategy

The tests cover:

- The smallest valid prime-related values.
- Palindromic primes.
- Candidates whose reverse is composite.
- A range with multiple answers.
- A range with no answer.
- A one-element interval.
- Inclusive lower and upper boundaries.
- Composite values and values below the prime domain.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `10 100` | `13 17 31 37 71 73 79 97` | Main example; multiple valid answers |
| 2 | `20 40` | `31 37` | Smaller interval |
| 3 | `2 11` | `-1` | Only one-digit or palindromic primes |
| 4 | `13 13` | `13` | Single-element interval containing an answer |
| 5 | `14 14` | `-1` | Single-element interval without an answer |
| 6 | `1 10` | `-1` | Values below the two-digit Emirp domain |
| 7 | `70 80` | `71 73 79` | Several adjacent candidates, including rejected reversals |
| 8 | `90 100` | `97` | Upper end of a two-digit interval |
| 9 | `100 200` | `107 113 149 157 167 179 199` | Three-digit reversals and palindrome exclusion |
| 10 | `997 1000` | `-1` | Small interval near a power-of-ten boundary |

## Additional validation notes

- The expected output for each test is ordered increasingly.
- A test that includes a palindrome such as `101` checks that equality with the reversal is rejected.
- A test that includes `19` checks that a prime original value is rejected when its reverse is composite.
- The one-element tests verify that the loop does not accidentally require at least two candidates.

## Manual test procedure

1. Compile `Main.java`.
2. Run the program once per test case.
3. Compare the complete output line with the expected output.
4. Check that there are no extra spaces or debug messages.
5. Confirm that `-1` is printed only when no valid value exists.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

Then enter the two integers, for example:

```text
10 100
```

Expected:

```text
13 17 31 37 71 73 79 97
```
