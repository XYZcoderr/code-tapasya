# Problem Statement — RangeGuard Compliance Window

## Story

A remote environmental station records integer signal identifiers during a calibration window. The operations team wants a report of identifiers that pass a simple eligibility policy. The station must inspect the entire requested interval and list qualifying identifiers in ascending order.

## Problem

Given inclusive integer bounds `L` and `R`, and a positive divisor `K`, print every integer `x` satisfying all of these conditions:

1. `L <= x <= R`.
2. `x % K == 0`.
3. `x % 2 != 0`.
4. `x % 3 != 0`.

If no integer qualifies, print `No qualifying readings`.

## Input

One line containing three integers: `L R K`.

## Output

Print qualifying values separated by one space, in ascending order. If there are none, print the exact message above.

## Example

Input:
```text
1 30 5
```

Output:
```text
5 25
```

Explanation: multiples of five in the interval are 5, 10, 15, 20, 25, 30. Only 5 and 25 are neither divisible by two nor by three.

## Boundary example

Input:
```text
10 20 6
```

Output:
```text
No qualifying readings
```

The multiples of six are divisible by two and three, so none can pass.
