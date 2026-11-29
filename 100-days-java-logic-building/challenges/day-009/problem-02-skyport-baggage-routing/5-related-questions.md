# Related Practice — Decision Trees

These are additional practice prompts, not official Day 9 questions.

## 1. Cloud Job Scheduler
1. Invalid job definition -> `REJECT`.
2. Otherwise machine unavailable -> `WAIT`.
3. Otherwise urgent -> `PRIORITY_QUEUE`.
4. Otherwise -> `NORMAL_QUEUE`.

Focus: ordered routing.

## 2. Online Payment Gateway
1. Invalid request signature -> `REJECT`.
2. Otherwise restricted account -> `REVIEW`.
3. Otherwise unsupported currency -> `UNSUPPORTED_CURRENCY`.
4. Otherwise amount above instant limit -> `MANUAL_REVIEW`.
5. Otherwise -> `PROCESS`.

Focus: a deeper tree with several leaves.

## 3. Content Delivery Router
1. Content unavailable -> `ORIGIN_FETCH`.
2. Otherwise private content -> `AUTHENTICATED_FETCH`.
3. Otherwise region restricted -> `REGIONAL_BLOCK`.
4. Otherwise -> `CACHE_DELIVERY`.

Focus: policy checks before delivery.

## 4. Examination Entry
1. Invalid hall ticket -> `DENY`.
2. Otherwise late arrival -> `DENY`.
3. Otherwise identity verification failed -> `VERIFY_AT_DESK`.
4. Otherwise -> `ALLOW_ENTRY`.

Focus: two different paths can lead to the same output.

## Self-review
- Did I preserve priority?
- Did I nest conditions at the right level?
- Does each valid input reach one leaf?
- Did I test cases where several properties are true?
- Can I explain why a condition is ignored on a selected path?
