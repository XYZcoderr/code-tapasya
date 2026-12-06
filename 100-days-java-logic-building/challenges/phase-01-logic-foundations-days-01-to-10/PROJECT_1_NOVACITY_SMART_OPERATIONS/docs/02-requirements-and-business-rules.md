# 02. Requirements

## Functional requirements
- **FR-01:** Display four choices: 1 Emergency, 2 Traffic, 3 Billing, 4 Facility Access.
- **FR-02:** Any integer menu choice outside 1–4 prints `INVALID_MODULE`.
- **FR-03:** A valid choice reads only that service's inputs.
- **FR-04:** Validate every input against the specified range or flag domain.
- **FR-05:** Apply business rules in the exact documented order.
- **FR-06:** Produce deterministic output.
- **FR-07:** Terminate after one service operation.

## Non-functional requirements
| Requirement | Meaning |
|---|---|
| Clarity | Readable names and straightforward conditionals |
| Determinism | Same inputs always produce same result |
| Correctness | Exact ranges, formulas, and precedence |
| Beginner accessibility | Phase 1 concepts only |
| Testability | Every branch has relevant test cases |
| Portability | Standard Java APIs only |

## Input constraints
All input values are integers. Flags are exactly 0 or 1. Numeric values outside documented ranges are invalid. Non-numeric input recovery is outside this phase because it introduces additional input and exception-handling concepts.

## Technical constraints
- Java 8 or later; one source file `Main.java`.
- One class `Main`; Java-required `main` method is allowed.
- No additional user-defined methods.
- No loops, arrays, collections, switch, ternary operators, recursion, exception handling, or external libraries.

## Assumptions
1. `1` means Yes and `0` means No.
2. All money is represented in whole Indian rupees.
3. Electricity slab rates are progressive.
4. Rules are simplified for learning and are not live municipal policies.
