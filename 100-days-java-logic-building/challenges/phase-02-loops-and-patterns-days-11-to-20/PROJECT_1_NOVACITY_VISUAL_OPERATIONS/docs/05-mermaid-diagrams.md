# 5. Mermaid Diagrams

## Application flow
```mermaid
flowchart TD
 A([Start]) --> B[Display menu]
 B --> C[/Read choice/]
 C --> D{Choice}
 D -->|1 to 8| E[Read parameters]
 E --> F{Valid?}
 F -->|No| G[Print validation message]
 G --> B
 F -->|Yes| H[Execute selected loop algorithm]
 H --> I[Print result]
 I --> B
 D -->|9| J([Exit])
 D -->|Other| K[Print invalid option]
 K --> B
```

## Nested grid traversal
```mermaid
flowchart TD
 A([Start]) --> B[row = 1]
 B --> C{row <= rows?}
 C -->|No| Z([Complete])
 C -->|Yes| D[column = 1]
 D --> E{column <= columns?}
 E -->|No| F[Print newline]
 F --> G[row = row + 1]
 G --> C
 E -->|Yes| H[Evaluate cell rule]
 H --> I[Print cell]
 I --> J[column = column + 1]
 J --> E
```

## Checkerboard rule
```mermaid
flowchart TD
 A[Visit coordinate] --> B{"(row + column) % 2 == 0?"}
 B -->|Yes| C[Print X]
 B -->|No| D[Print O]
 C --> E[Next column]
 D --> E
```

## Range count
```mermaid
flowchart TD
 A[Read L, R, K] --> B[count = 0; value = L]
 B --> C{value <= R?}
 C -->|No| G[Print count]
 C -->|Yes| D{value % K == 0?}
 D -->|Yes| E[count = count + 1]
 D -->|No| F[Keep count]
 E --> H[value = value + 1]
 F --> H
 H --> C
 G --> I([End])
```
