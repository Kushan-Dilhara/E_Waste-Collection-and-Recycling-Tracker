# Tracking & Chain-of-Custody Service - Member 5

Port **8085** · database **ewaste_tracking** · base package `com.ewaste.trackingservice`

Already done for you: `TrackingServiceApplication`, `application.yml`, `common/BaseEntity`,
and the whole `exception` package (error handling, including errors from Feign calls).

Create these packages next to `common` and `exception`, exactly like user-service:
`model`, `dto`, `repository`, `service`, `controller` (and `client` for Feign clients).

## What you build
The chain of custody: every status change of every device, recycler assignment and certificates.

### Suggested entities
- `TrackingEvent` (extends BaseEntity): deviceId, fromStatus, toStatus, note, performedBy.
- `Certificate` (extends BaseEntity): deviceId, type (RECYCLING / DATA_DESTRUCTION), certificateNumber, issuedAt.

### STATE PATTERN (design-pattern marks)
Lifecycle: REGISTERED -> SCHEDULED -> COLLECTED -> AT_FACILITY -> RECYCLED
- interface `DeviceState { DeviceState next(String target); }` with one class per state, OR an enum where each constant overrides `canMoveTo(...)`.
- An invalid jump (e.g. REGISTERED -> RECYCLED) throws BusinessRuleException -> HTTP 400.

### Endpoints (all under `/api/tracking`)
| Method | Path | Purpose |
|---|---|---|
| PUT | /api/tracking/{deviceId}/status | Move to the next status (validated by the state pattern) |
| POST | /api/tracking/{deviceId}/assign-recycler/{recyclerId} | Assign a recycler (check can-accept first) |
| GET | /api/tracking/{deviceId}/history | All events, oldest first |
| GET | /api/tracking/{deviceId}/certificate | Certificates once RECYCLED |

### Calls other services
- device-service: `GET /api/devices/{id}`, `PATCH /api/devices/{id}/status`
- recycler-service: `GET /api/recyclers/{id}/can-accept`, `PUT /api/recyclers/{id}/load`
