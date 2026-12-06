# 3. Domain Model and Architecture

## Conceptual entities
| Concept | Meaning |
|---|---|
| Telemetry reading | Signed integer supplied by the operator |
| Digit cursor | Remaining magnitude whose digits are not processed |
| Accumulator | Sum or reversed value built so far |
| Transformation pass | One complete digit-sum calculation |
| Stabilized reading | Final single-digit result |

## Architecture
Input → menu choice → validation → selected arithmetic algorithm → result formatting → menu again.

No database or remote service is required. Every result is deterministic and derived from one integer input.

## Responsibility map
- `countDigits`: repeatedly remove digits and count them.
- `sumDigits`: extract and accumulate digits.
- `reverseInteger`: rebuild digits in reverse order using a wider numeric type.
- `isPalindrome`: compare the original non-negative value with its reverse.
- `digitalRootByLoops`: repeatedly call the digit-sum logic until one digit remains.
- `readInteger`: read a value from the console.
