# 3. Domain Model and Architecture

This is a small procedural console application. A database or service layer would add no value because every result is calculated from the current input.

## Conceptual entities
| Concept | Meaning |
|---|---|
| Operator | Person selecting an operation |
| Display request | Operation and dimensions |
| Grid coordinate | A row-column pair |
| Cell rule | Condition deciding what is printed |
| Range request | Inclusive bounds and positive divisor |
| Result | Pattern or integer count |

## Request lifecycle
Input → menu decision → parameter reading → validation → loop algorithm → output → menu again.

## Responsibility map
- `main`: menu lifecycle and selection.
- `printGrid`: nested traversal.
- `printCheckerboard`: coordinate parity.
- `printHollowSquare`: boundary condition.
- `printRepeatedRowLadder`: row-dependent repetition.
- `printConsecutiveNumberTriangle`: persistent sequence counter.
- `printPyramid`: spaces and star relationship.
- `printDiamond`: expanding and contracting halves.
- `countDivisible`: inclusive scan and accumulator.

Methods are used only to name operations and keep the menu readable; no advanced object-oriented concepts are required.
