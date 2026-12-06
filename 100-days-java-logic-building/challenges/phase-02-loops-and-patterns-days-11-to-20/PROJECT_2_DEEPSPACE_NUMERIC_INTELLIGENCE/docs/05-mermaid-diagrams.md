# 5. Mermaid Diagrams

## Menu and operation selection
```mermaid
flowchart TD
 A([Start]) --> B[Display menu]
 B --> C[/Read choice and integer/]
 C --> D{Operation}
 D -->|Count| E[Count digits]
 D -->|Sum| F[Sum digits]
 D -->|Reverse| G[Reverse with overflow check]
 D -->|Palindrome| H[Validate non-negative, then compare]
 D -->|Stabilize| I[Repeat digit sum]
 E --> J[Print result]
 F --> J
 G --> J
 H --> J
 I --> J
 J --> B
 D -->|Exit| K([End])
 D -->|Invalid| L[Print validation message]
 L --> B
```

## One digit-sum pass
```mermaid
flowchart TD
 A[Set sum = 0, remaining = number] --> B{remaining > 0?}
 B -->|No| F[Return sum]
 B -->|Yes| C[digit = remaining % 10]
 C --> D[sum = sum + digit]
 D --> E[remaining = remaining / 10]
 E --> B
```

## Repeated digit sum
```mermaid
flowchart TD
 A[Read non-negative number] --> B{number >= 10?}
 B -->|No| G[Print number]
 B -->|Yes| C[Start digit-sum pass]
 C --> D[Extract and accumulate each digit]
 D --> E[Replace number with sum]
 E --> B
 G --> H([End])
```

## Reverse with range check
```mermaid
flowchart TD
 A[Read signed integer] --> B[Store sign and long magnitude]
 B --> C{Magnitude > 0?}
 C -->|Yes| D[Extract last digit]
 D --> E[Append digit to reversed value]
 E --> F[Remove last digit]
 F --> C
 C -->|No| G[Apply original sign]
 G --> H{Within int bounds?}
 H -->|No| I[Print OVERFLOW]
 H -->|Yes| J[Print reversed integer]
```
