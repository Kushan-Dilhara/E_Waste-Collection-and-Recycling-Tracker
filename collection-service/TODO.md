# Collection Scheduling Service - Member 3

Port **8083** · database **ewaste_collections** · base package `com.ewaste.collectionservice`

Already done for you: `CollectionServiceApplication`, `application.yml`, `common/BaseEntity`,
and the whole `exception` package (error handling, including errors from Feign calls).

Create these packages next to `common` and `exception`, exactly like user-service:
`model`, `dto`, `repository`, `service`, `controller` (and `client` for Feign clients).

## What you build
Book pickups for registered devices, with time slots that have a capacity limit.

### Suggested entities
- `Collection` (extends BaseEntity): userId, list of deviceIds (`@ElementCollection`), pickupDate, timeSlot (enum MORNING / AFTERNOON / EVENING), area/city, address, status (BOOKED, COLLECTED, CANCELLED).

### Business rules (great for validation marks)
- pickupDate must be in the future (`@Future`).
- Maximum N collections per area per date + slot (e.g. 5). Full -> throw BusinessRuleException.
- Cannot cancel a collection that is already COLLECTED.
- Every device in the booking must exist and belong to the user (call device-service).

### Endpoints (all under `/api/collections`)
| Method | Path | Purpose |
|---|---|---|
| POST | /api/collections | Book a pickup |
| GET | /api/collections/{id} | Get one booking |
| GET | /api/collections/user/{userId} | Bookings of a user |
| GET | /api/collections/slots?date=2026-12-20&city=Colombo | Free capacity per slot |
| PUT | /api/collections/{id}/collected | Mark as collected (and update device status via device-service) |
| DELETE | /api/collections/{id} | Cancel a booking |

### Calls other services
- user-service `GET /api/users/{id}`
- device-service `GET /api/devices/{id}` and `PATCH /api/devices/{id}/status`
