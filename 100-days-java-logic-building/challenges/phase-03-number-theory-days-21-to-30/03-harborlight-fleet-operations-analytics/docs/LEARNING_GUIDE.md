# Learning Guide — Harborlight Fleet Operations

## Prerequisites

- Variables
- `for` loops
- Conditions
- Integer arithmetic
- Reading a sequence of values

## Core concepts

### Counting versus accumulation

A counter answers “how many readings satisfy this rule?” An accumulator answers “what is the combined value so far?” They are updated differently and should have names that reveal their meaning.

### Running total

A running total is updated immediately after reading each value. It describes the prefix of the input processed so far, not the final total.

### Minimum and maximum

Each new reading is compared against the best value seen so far. This avoids storing the complete input sequence.

### Loop invariant

The invariant explains what every state variable means after each iteration. It is a practical correctness tool, not just a mathematical phrase.

## Common mistakes

- Updating the total after printing the running total.
- Using `>= threshold` when the rule says strictly greater.
- Forgetting zero-activity days.
- Initializing minimum to zero, which would be wrong when every reading is positive.
- Dividing by zero when the number of days is zero.
- Confusing final total with running total.
- Assuming integer average retains fractional values.

## Extensions

1. Count days below a safety threshold.
2. Count consecutive days above the threshold.
3. Detect the longest streak of zero-activity days.
4. Print a simple text bar chart using nested loops.
5. Compare the first half and second half of the reporting window.
6. Add a second threshold and classify each day into three bands.

## Interview questions

1. What is the loop invariant?
2. Why can the input be processed without an array?
3. What is the difference between a counter and an accumulator?
4. Why is the algorithm O(D) time and O(1) auxiliary space?
5. How would you avoid overflow if daily counts were much larger?
