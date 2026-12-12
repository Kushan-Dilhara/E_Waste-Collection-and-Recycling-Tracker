# Device Registry Service - Member 2

Port **8082** · database **ewaste_devices** · base package `com.ewaste.deviceservice`

Already done for you: `DeviceServiceApplication`, `application.yml`, `common/BaseEntity`,
and the whole `exception` package (error handling, including errors from Feign calls).

Create these packages next to `common` and `exception`, exactly like user-service:
`model`, `dto`, `repository`, `service`, `controller` (and `client` for Feign clients).

## What you build
Register old devices so they can be collected and recycled.

### Suggested entity: `Device` (extends BaseEntity)
| Field | Type | Notes |
|---|---|---|
| ownerId | Long | id of a user in user-service (check it exists with `UserClient`) |
| deviceType | enum `DeviceType` | LAPTOP, MOBILE_PHONE, TABLET, BATTERY, TELEVISION, DESKTOP |
| brand | String | |
| model | String | |
| weightKg | double | must be > 0 |
| condition | enum | WORKING, DAMAGED, DEAD |
| containsPersonalData | boolean | true = needs a data-destruction certificate |
| status | enum | REGISTERED (default). Tracking service changes it later. |

### OOP / pattern ideas
- Abstract class or interface for device behaviour, e.g. `getHazardLevel()` that is different for BATTERY and TELEVISION (POLYMORPHISM).
- Factory pattern: `DeviceFactory.create(type, ...)` that builds the right object.

### Endpoints (all under `/api/devices`)
| Method | Path | Purpose |
|---|---|---|
| POST | /api/devices | Register a device (validate owner exists via UserClient) |
| GET | /api/devices/{id} | Get one device |
| GET | /api/devices?type=LAPTOP&ownerId=1 | Search and filter |
| GET | /api/devices/user/{userId} | All devices of one user |
| PUT | /api/devices/{id} | Update a device |
| PATCH | /api/devices/{id}/status | Change status (called by tracking-service) |
| DELETE | /api/devices/{id} | Delete (only if status is REGISTERED) |

### Calls other services
- user-service: `GET /api/users/{id}` - already written for you in `client/UserClient.java`.
