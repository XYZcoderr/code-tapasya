# 1. Problem Statement — NovaCity Visual Operations Console

## Background
NovaCity operates traffic intersections, pedestrian zones, public information boards, and monitoring stations. During training and maintenance, operators need a deterministic text console that can render simple layouts and calculate eligibility counts.

## Problem
Build a Java console program that allows an operator to choose a display or calculation:
- Rectangular grid of markers.
- Alternating checkerboard.
- Hollow square perimeter.
- Repeated-row number ladder.
- Consecutive-number triangle.
- Centered pyramid.
- Symmetric diamond.
- Count numbers divisible by a selected divisor in an inclusive range.

## Users
A city operations trainee selects an operation, enters dimensions or numeric values, and reads the output.

## Success criteria
1. Each menu option follows its exact output rule.
2. Every required row and column is visited exactly once.
3. Boundary and interior cells are distinguished correctly.
4. Checkerboard symbols alternate in both directions.
5. Numeric patterns follow their row and sequence rules.
6. The range includes both endpoints.
7. Invalid dimensions, ranges, and divisors are rejected.
8. The menu remains available until Exit is selected.

## Out of scope
Live traffic data, graphics, network calls, persistence, authentication, scheduling, and concurrency.

## Why Phase 2?
The project combines counting, nested loops, row-column relationships, parity, accumulators, numerical patterns, and symmetry.
