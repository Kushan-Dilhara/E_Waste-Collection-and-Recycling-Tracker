# Rewards & Impact Service - Member 6

Port **8086** · database **ewaste_rewards** · base package `com.ewaste.rewardsservice`

Already done for you: `RewardsServiceApplication`, `application.yml`, `common/BaseEntity`,
and the whole `exception` package (error handling, including errors from Feign calls).

Create these packages next to `common` and `exception`, exactly like user-service:
`model`, `dto`, `repository`, `service`, `controller` (and `client` for Feign clients).

## What you build
Reward points for recycling, and environmental impact reports.

### Suggested entities
- `RewardAccount` (extends BaseEntity): userId (unique), pointsBalance, totalKgRecycled.
- `RewardTransaction` (extends BaseEntity): userId, deviceId (unique - never reward the same device twice), points, reason.

### STRATEGY PATTERN (design-pattern marks)
`interface RewardStrategy { int calculatePoints(double weightKg); }`
with `LaptopRewardStrategy`, `PhoneRewardStrategy`, `BatteryRewardStrategy` ... picked by device type (POLYMORPHISM).

### Endpoints
| Method | Path | Purpose |
|---|---|---|
| POST | /api/rewards/award/{deviceId} | Award points - only if tracking says the device is RECYCLED |
| GET | /api/rewards/user/{userId} | Balance and history |
| POST | /api/rewards/user/{userId}/redeem?points=100 | Redeem a voucher (cannot go below 0) |
| GET | /api/impact/summary | Total kg diverted, devices recycled, hazardous items handled |
| GET | /api/impact/by-type | Totals per device type |

### Calls other services
- tracking-service: `GET /api/tracking/{deviceId}/history` (check RECYCLED)
- device-service: `GET /api/devices/{id}` (weight and type)
