# Recycler & Facility Service - Member 4

Port **8084** · database **ewaste_recyclers** · base package `com.ewaste.recyclerservice`

Already done for you: `RecyclerServiceApplication`, `application.yml`, `common/BaseEntity`,
and the whole `exception` package (error handling, including errors from Feign calls).

Create these packages next to `common` and `exception`, exactly like user-service:
`model`, `dto`, `repository`, `service`, `controller` (and `client` for Feign clients).

## What you build
Licensed recycling facilities, which device types each accepts, and their capacity.

### Suggested entity: `Recycler` (extends BaseEntity)
name, licenceNumber (unique), licenceExpiryDate, city, address, acceptedTypes (`@ElementCollection` of a DeviceType enum), dailyCapacityKg, currentLoadKg, active.

### Business rules
- licenceNumber must be unique (DuplicateResourceException -> 409).
- A recycler with an expired licence cannot accept devices.
- Capacity: currentLoadKg + weight must not exceed dailyCapacityKg.

### Endpoints (all under `/api/recyclers`)
| Method | Path | Purpose |
|---|---|---|
| POST | /api/recyclers | Register a recycler |
| GET | /api/recyclers/{id} | Get one |
| GET | /api/recyclers?accepts=BATTERY&city=Colombo | Search and filter |
| GET | /api/recyclers/{id}/can-accept?type=BATTERY&weightKg=0.5 | Used by tracking-service |
| PUT | /api/recyclers/{id} | Update |
| PUT | /api/recyclers/{id}/load?weightKg=2.5 | Add load when a device is assigned |
| DELETE | /api/recyclers/{id} | Deactivate |

### Calls other services
None required (other services call you). This keeps it simple - add extra reports instead, e.g. recyclers whose licence expires within 30 days.
