# 01. Problem Statement — NovaCity Smart Operations Control Center

## The story
NovaCity is a growing city. Operators receive emergency requests, traffic conditions, household electricity readings, and facility-access requests. Today, many decisions are made manually. The municipality wants a small program that applies consistent rules and returns a clear outcome.

Build the first version of the **NovaCity Smart Operations Control Center** in Java.

## Project objective
The application must:
1. Display a four-option service menu.
2. Accept one module selection.
3. Read that module's inputs.
4. Validate all inputs.
5. Apply the documented business rules in order.
6. Print the exact result.
7. Terminate after one operation.

## Four services
### A. Emergency Response
Choose a response category using severity, depot availability, flood risk, and priority authorisation.

### B. Smart Traffic Management
Classify congestion or select emergency priority / maintenance mode using vehicle count, emergency-vehicle status, and signal cycle number.

### C. Electricity Billing
Calculate an energy charge using progressive slabs, then add a fixed service charge and optional overdue penalty.

### D. Facility Access Control
Grant access, deny access, or require an escort based on age, visitor category, identity validity, and facility restriction.

## Why this project matters
Real software contains decision engines: payment approvals, access control, shipment routing, eligibility checks, pricing, and request prioritisation. The hard part is not typing `if`. It is deciding which rules apply, how they combine, where boundaries lie, and what happens when several conditions are true.

## Out of scope
No repeating menu, multiple-record processing, file or database access, network communication, graphical interface, authentication system, multithreading, or object-oriented modelling. These are intentionally deferred to later learning phases.

## Success definition
The application compiles, passes all specified tests, handles invalid numeric ranges, and the learner can explain every decision and its precedence.
