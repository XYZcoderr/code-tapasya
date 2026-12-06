# 7. Code Walkthrough

The menu loop separates user interaction from numeric algorithms. Each operation is implemented in a named method so the same digit-processing logic can be understood in isolation.

`countDigits` uses `do-while` because zero must count as one digit. The working value is a `long` magnitude so the minimum Java integer is safe.

`sumDigits` uses a `while` loop. For zero, the loop does not run and the initialized sum of zero is correct.

`reverseInteger` uses a `long` intermediate. It extracts the last digit, appends it to the reversed value, and removes it from the remaining magnitude. Only after applying the sign does it compare with the Java integer limits.

`isPalindrome` rejects negative input according to the business rule. For a non-negative number, it compares the original value with the reversed value.

`digitalRootByLoops` is the outer transformation loop. Each pass calls `sumDigits`, then replaces the current value. The loop stops when current is below 10.

The implementation intentionally does not use strings, arrays, or collections to inspect digits.
