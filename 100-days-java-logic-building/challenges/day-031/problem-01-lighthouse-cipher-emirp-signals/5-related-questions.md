# Related Questions and Guided Extensions

These questions extend the same enumeration pattern. They are not part of the required input/output contract for the current problem.

## 1. Prime numbers in a range

**Question:** Given `L` and `R`, print every prime number in the inclusive interval.

**What changes?** Remove the reversal and distinctness conditions. The candidate predicate becomes only `isPrime(candidate)`.

**Learning objective:** Isolate the range scan from the property being tested.

## 2. Emirp count instead of Emirp list

**Question:** Print how many Emirp numbers exist in the interval.

**What changes?** Replace the output collection with a counter.

**Learning objective:** Distinguish between enumerating values and aggregating a property over an enumerated set.

## 3. Find the first Emirp number

**Question:** Print the smallest Emirp number in the interval, or `-1` if none exists.

**What changes?** The search may stop at the first valid candidate because candidates are visited in increasing order.

**Learning objective:** Understand when early termination is valid and why it is invalid in the original task.

## 4. Count Emirp numbers by digit length

**Question:** For a range, report how many Emirp values have two digits, three digits, four digits, and so on.

**Learning objective:** Combine enumeration with classification and multiple counters.

## 5. Generate all Emirp numbers up to a limit

**Question:** Given `N`, print every Emirp number from `2` through `N`.

**Learning objective:** Understand how a range beginning at a fixed lower bound changes the input contract, but not the central enumeration strategy.

## 6. Improve repeated primality checks

**Question:** If the upper bound becomes very large and many values must be tested, how could a Sieve of Eratosthenes help?

**Learning objective:** Recognize that the current method tests candidates independently. A sieve preprocesses primality information for an entire bounded domain, trading extra memory for faster repeated queries.

## 7. Handle a wider numeric range

**Question:** How would the design change if input values could exceed the `int` range?

**Learning objective:** Review `long`, overflow-safe reversal, and the cost of primality testing for large values. Do not simply change the input type without reviewing every intermediate calculation.

## Reflection prompts

1. Why does the problem require the reversed value to be different?
2. Why is a prime number not automatically an Emirp?
3. Why can the algorithm reject a composite original number without calculating its reverse?
4. Why is stopping after the first answer incorrect here?
5. What is the difference between the cost of scanning the interval and the cost of validating one candidate?
