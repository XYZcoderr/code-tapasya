# Related Practice — Decision Trees

These are extension prompts, not additional official Day 9 problems.

## 1. Greenhouse Controller
1. If emergency power is unavailable, print `SHUTDOWN`.
2. Otherwise, if temperature exceeds the danger limit, print `COOL`.
3. Otherwise, if soil is dry, print `WATER`.
4. Otherwise, print `MAINTAIN`.

Focus: priority and mutually exclusive outcomes.

## 2. Online Order Fulfilment
1. If payment is not confirmed, print `PAYMENT_PENDING`.
2. Otherwise, if stock is unavailable, print `BACKORDER`.
3. Otherwise, if express delivery was selected, print `EXPRESS_DISPATCH`.
4. Otherwise, print `STANDARD_DISPATCH`.

Focus: translating a business workflow into a chain.

## 3. Network Incident Triage
1. If the monitoring agent is unavailable, print `CHECK_MONITORING`.
2. Otherwise, if the service is down, print `PAGE_ON_CALL`.
3. Otherwise, if latency exceeds the warning limit, print `INVESTIGATE_LATENCY`.
4. Otherwise, print `NO_ACTION`.

Focus: distinguishing missing measurements from a healthy service.

## Self-review
- Did I draw the root and all leaves?
- Did I preserve rule priority?
- Did I nest branch-specific checks correctly?
- Does every valid input reach one leaf?
- Did I test values immediately below and at every threshold?
