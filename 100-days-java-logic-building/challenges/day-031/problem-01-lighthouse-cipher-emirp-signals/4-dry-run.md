# Detailed Dry Run — The Lighthouse Cipher

## Input

```text
10 40
```

The program must inspect every integer from `10` through `40`, including both endpoints.

## Initial state

- `left = 10`
- `right = 40`
- `result` is empty.
- The first candidate is `10`.

## Candidate inspection

### Candidate 10

- `isPrime(10)` returns `false` because `10 % 2 == 0`.
- `isEmirp(10)` returns `false`.
- Nothing is appended.

### Candidate 11

- `isPrime(11)` returns `true`.
- Reverse of `11` is `11`.
- The reverse equals the original, so it is rejected.
- The result remains empty.

### Candidate 13

- `isPrime(13)` returns `true`.
- Reverse of `13` is `31`.
- `31` is prime.
- `31 != 13`.
- Append `13`.

Result: `13`

### Candidate 17

- `isPrime(17)` returns `true`.
- Reverse of `17` is `71`.
- `71` is prime.
- `71 != 17`.
- Append `17`.

Result: `13 17`

### Candidate 19

- `isPrime(19)` returns `true`.
- Reverse of `19` is `91`.
- `91 % 7 == 0`, so `91` is not prime.
- Reject `19`.

Result remains: `13 17`

### Candidates 20 through 30

- Even numbers are rejected by the original primality test.
- `21`, `25`, and `27` are composite.
- `23` and `29` are prime, but their reversals `32` and `92` are composite.
- None is appended.

### Candidate 31

- `isPrime(31)` returns `true`.
- Reverse is `13`.
- `13` is prime.
- The values differ.
- Append `31`.

Result: `13 17 31`

### Candidate 37

- `isPrime(37)` returns `true`.
- Reverse is `73`.
- `73` is prime.
- The values differ.
- Append `37`.

Result: `13 17 31 37`

### Remaining candidates 38, 39, and 40

- `38` and `40` are even.
- `39` is divisible by `3`.
- All are rejected.

## Final output

```text
13 17 31 37
```

## Loop-boundary verification

The loop starts at `10` and continues while `candidate <= 40`.

The values visited are:

`10, 11, 12, ..., 39, 40`

There are exactly:

\[
40 - 10 + 1 = 31
\]

iterations.

This confirms that neither endpoint is skipped.

## Dry-run checklist

- [x] Original number is tested for primality.
- [x] Reversal is calculated only when needed.
- [x] Palindromic values are excluded.
- [x] Reversed number is tested for primality.
- [x] Every candidate in the inclusive interval is visited.
- [x] Accepted values remain in increasing order.
- [x] No candidate is printed before all conditions pass.
