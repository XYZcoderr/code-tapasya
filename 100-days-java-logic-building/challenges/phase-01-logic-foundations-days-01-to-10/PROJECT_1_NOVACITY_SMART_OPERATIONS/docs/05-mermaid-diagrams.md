# 05. Logic Design and Mermaid Diagrams

## Overall application flow
```mermaid
flowchart TD
 A([Start]) --> B[Display menu]
 B --> C[Read choice]
 C --> D{Choice 1 to 4?}
 D -->|No| E[Print INVALID_MODULE]
 D -->|Yes| F{Selected module}
 F -->|1| G[Emergency inputs]
 F -->|2| H[Traffic inputs]
 F -->|3| I[Billing inputs]
 F -->|4| J[Facility inputs]
 G --> K[Validate and apply rules]
 H --> K
 I --> K
 J --> K
 K --> L[Print result]
 E --> M([End])
 L --> M
```

## Reusable decision pipeline
```mermaid
flowchart TD
 A([Receive inputs]) --> B[Validate ranges and flags]
 B --> C{All valid?}
 C -->|No| D[Invalid result]
 C -->|Yes| E[Check highest-priority rule]
 E --> F{Matched?}
 F -->|Yes| G[Select result]
 F -->|No| H[Check next rule]
 H --> I{Matched?}
 I -->|Yes| G
 I -->|No| J[Continue ordered checks]
 J --> K[Final fallback]
 K --> G
 D --> L([Print])
 G --> L
```

## Emergency response
```mermaid
flowchart TD
 A([Emergency]) --> B{Severity 1..5 and flags 0/1?}
 B -->|No| X[INVALID_REQUEST]
 B -->|Yes| C{Depot available?}
 C -->|No| D[DEPOT_UNAVAILABLE]
 C -->|Yes| E{Severity is 5?}
 E -->|Yes| F[CRITICAL_RESPONSE]
 E -->|No| G{Flood risk?}
 G -->|Yes| H[FLOOD_RESPONSE]
 G -->|No| I{Severity >= 3 AND priority pass?}
 I -->|Yes| J[PRIORITY_RESPONSE]
 I -->|No| K[STANDARD_RESPONSE]
```

## Traffic management
```mermaid
flowchart TD
 A([Traffic inputs]) --> B{All inputs valid?}
 B -->|No| X[INVALID_INPUT]
 B -->|Yes| C{Emergency vehicle?}
 C -->|Yes| D[EMERGENCY_PRIORITY]
 C -->|No| E{Cycle divisible by 5?}
 E -->|Yes| F[MAINTENANCE_MODE]
 E -->|No| G{Vehicles <= 50?}
 G -->|Yes| H[LOW_CONGESTION]
 G -->|No| I{Vehicles <= 150?}
 I -->|Yes| J[MODERATE_CONGESTION]
 I -->|No| K[HIGH_CONGESTION]
```

## Electricity billing
```mermaid
flowchart TD
 A([Billing inputs]) --> B{Units 0..10000 and overdue 0/1?}
 B -->|No| X[INVALID_INPUT]
 B -->|Yes| C{Units <= 100?}
 C -->|Yes| D[Energy = units * 3]
 C -->|No| E{Units <= 300?}
 E -->|Yes| F["Energy = 100*3 + (units-100)*5"]
 E -->|No| G["Energy = 100*3 + 200*5 + (units-300)*7"]
 D --> H[Add service charge]
 F --> H
 G --> H
 H --> I{Overdue?}
 I -->|Yes| J[Add 100 penalty]
 I -->|No| K[Penalty = 0]
 J --> L[Print itemized bill]
 K --> L
```

## Facility access
```mermaid
flowchart TD
 A([Visitor request]) --> B{All inputs valid?}
 B -->|No| X[INVALID_INPUT]
 B -->|Yes| C{Identity valid?}
 C -->|No| D[DENIED_INVALID_ID]
 C -->|Yes| E{Restricted AND not staff?}
 E -->|Yes| F[DENIED_RESTRICTED]
 E -->|No| G{Guest AND age < 18?}
 G -->|Yes| H[ESCORT_REQUIRED]
 G -->|No| I[ACCESS_GRANTED]
```

## Concept map
```mermaid
mindmap
 root((Phase 1 Logic Foundations))
  Conditions
   if
   else if
   else
  Multiple conditions
   AND
   OR
   NOT
  Comparisons
   Greater than
   Less than
   Equality
  Divisibility
   Remainder operator
  Boundaries
   Inclusive ranges
   Adjacent ranges
  Piecewise logic
   Electricity slabs
  Classification
   Congestion
   Visitor outcomes
  Decision trees
   Emergency
   Traffic
   Access
  Combined reasoning
   Validation
   Precedence
   Fallback
```

## Diagram reading guide
- Rectangle: operation or result.
- Diamond: condition or decision.
- Each branch: one possible outcome.
- Order matters when multiple conditions can be true.
- The final fallback covers valid cases not matched earlier.

Before coding, write each decision as: condition → result if true → next check if false.
