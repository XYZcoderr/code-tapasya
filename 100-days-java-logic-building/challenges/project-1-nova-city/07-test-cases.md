# 07. Test Cases

Run each case as a separate program execution: first enter the menu choice, then the module inputs. Tests cover normal values, invalid values, boundaries, and precedence.

## Menu
| ID | Input | Expected |
|---|---:|---|
| M01–M04 | 1, 2, 3, 4 | Corresponding module starts |
| M05 | 0 | `INVALID_MODULE` |
| M06 | 5 | `INVALID_MODULE` |
| M07 | -1 | `INVALID_MODULE` |

## Emergency — input order: severity depot flood priority
| ID | Input | Expected |
|---|---|---|
| E01 | `1 1 0 0` | `STANDARD_RESPONSE` |
| E02 | `2 1 0 1` | `STANDARD_RESPONSE` |
| E03 | `3 1 0 1` | `PRIORITY_RESPONSE` |
| E04 | `4 1 1 1` | `FLOOD_RESPONSE` |
| E05 | `5 1 0 0` | `CRITICAL_RESPONSE` |
| E06 | `5 1 1 1` | `CRITICAL_RESPONSE` |
| E07 | `4 0 1 1` | `DEPOT_UNAVAILABLE` |
| E08 | `0 1 0 0` | `INVALID_REQUEST` |
| E09 | `6 1 0 0` | `INVALID_REQUEST` |
| E10 | `3 1 0 0` | `STANDARD_RESPONSE` |
| E11 | `1 1 1 1` | `FLOOD_RESPONSE` |
| E12 | `1 1 0 2` | `INVALID_REQUEST` |
| E13 | `1 1 -1 0` | `INVALID_REQUEST` |
| E14 | `1 2 0 0` | `INVALID_REQUEST` |

## Traffic — input order: vehicles emergency cycle
| ID | Input | Expected |
|---|---|---|
| T01 | `0 0 1` | `LOW_CONGESTION` |
| T02 | `50 0 2` | `LOW_CONGESTION` |
| T03 | `51 0 2` | `MODERATE_CONGESTION` |
| T04 | `150 0 3` | `MODERATE_CONGESTION` |
| T05 | `151 0 3` | `HIGH_CONGESTION` |
| T06 | `500 0 3` | `HIGH_CONGESTION` |
| T07 | `120 0 10` | `MAINTENANCE_MODE` |
| T08 | `120 1 10` | `EMERGENCY_PRIORITY` |
| T09 | `501 0 2` | `INVALID_INPUT` |
| T10 | `20 2 1` | `INVALID_INPUT` |
| T11 | `20 0 0` | `INVALID_INPUT` |
| T12 | `20 0 1001` | `INVALID_INPUT` |
| T13 | `0 0 5` | `MAINTENANCE_MODE` |
| T14 | `500 0 999` | `HIGH_CONGESTION` |

## Billing — input order: units overdue
| ID | Input | Energy | Penalty | Total |
|---|---|---:|---:|---:|
| B01 | `0 0` | 0 | 0 | 50 |
| B02 | `1 0` | 3 | 0 | 53 |
| B03 | `100 0` | 300 | 0 | 350 |
| B04 | `101 0` | 305 | 0 | 355 |
| B05 | `299 0` | 1295 | 0 | 1345 |
| B06 | `300 0` | 1300 | 0 | 1350 |
| B07 | `301 0` | 1307 | 0 | 1357 |
| B08 | `500 1` | 2700 | 100 | 2850 |
| B09 | `10000 0` | 69200 | 0 | 69250 |
| B10 | `-1 0` | — | — | `INVALID_INPUT` |
| B11 | `10001 0` | — | — | `INVALID_INPUT` |
| B12 | `100 2` | — | — | `INVALID_INPUT` |
| B13 | `100 -1` | — | — | `INVALID_INPUT` |

## Facility — input order: age type validId restricted
| ID | Input | Expected |
|---|---|---|
| F01 | `30 1 1 0` | `ACCESS_GRANTED` |
| F02 | `30 2 1 1` | `ACCESS_GRANTED` |
| F03 | `30 1 1 1` | `DENIED_RESTRICTED` |
| F04 | `16 3 1 0` | `ESCORT_REQUIRED` |
| F05 | `18 3 1 0` | `ACCESS_GRANTED` |
| F06 | `16 3 0 0` | `DENIED_INVALID_ID` |
| F07 | `16 3 1 1` | `DENIED_RESTRICTED` |
| F08 | `0 1 1 0` | `ACCESS_GRANTED` |
| F09 | `120 1 1 0` | `ACCESS_GRANTED` |
| F10 | `121 1 1 0` | `INVALID_INPUT` |
| F11 | `30 0 1 0` | `INVALID_INPUT` |
| F12 | `30 4 1 0` | `INVALID_INPUT` |
| F13 | `30 1 2 0` | `INVALID_INPUT` |
| F14 | `30 1 1 2` | `INVALID_INPUT` |

## Test strategy checklist
- [ ] Minimum and maximum valid values
- [ ] Immediately below, on, and above each boundary
- [ ] Invalid flags
- [ ] Invalid menu values
- [ ] Overlapping conditions
- [ ] Precedence conflicts
- [ ] Every billing slab boundary
- [ ] Exact output text and numeric totals

Expected results are the test oracle. If code and expected output disagree, re-check the business rule and calculate independently before changing either.
