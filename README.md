# Home Repair Service Hub

## Setup
Requires Java 21 and PostgreSQL.
1. `createdb -U postgres homerepair`
2. Set DB_USERNAME and DB_PASSWORD if they are not `postgres`.
3. `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`)

Tables are created automatically.

## Endpoint examples
| Request | Body | Expected |
|---|---|---|
| POST /api/profiles | {"name":"Sam Patel","email":"sam@example.test","description":"Customer in North District","areaTags":["north-district"]} | 201 |
| POST /api/listings | {"title":"Leaking kitchen tap","description":"Kitchen tap leaks at the base","categoryTags":["plumbing"],"customerId":1} | 201 |
| GET /api/profiles, /api/listings | | 200 |
| GET /api/profiles/1, /api/listings/1 | | 200 |
| GET /api/profiles/search?tag=NORTH-District | | 200, Sam |
| GET /api/listings/search?tag=Plumbing | | 200, the tap request |
| GET /api/listings/search?tag=none | | 200, [] |
| GET /api/listings/by-owner/1 | | 200 |
| GET /api/listings/by-owner/99 | | 404 |
| GET /api/profiles/99 | | 404 |
| PUT /api/profiles/1 | all four profile fields | 200 |
| PUT /api/listings/1 | all four listing fields | 200 |
| PATCH /api/profiles/1 | {"name":"Sam P"} | 200, other fields kept |
| PATCH /api/listings/1 | {"title":"Tap leak"} | 200, other fields kept |
| POST /api/profiles (same email again) | same as first request | 409 |
| POST /api/profiles | {"name":""} | 400 |

## DTO decisions
- Separate create, replace, patch and response DTOs for each resource. Entities are never returned.
- IDs are generated and cannot be set by the client.
- PUT requires every editable field.
- PATCH changes only supplied fields. An explicit null is treated like an omitted field.
- Blank values and empty tag lists are rejected.

## Verification checklist
- [x] Create, list, and retrieve both profiles and listings; confirm GET responses contain DTO fields.
- [x] Replace each resource with PUT and patch one field on each resource; confirm other fields are preserved.
- [x] Confirm omitted and explicit-null PATCH fields are left unchanged.
- [x] Search tags using mixed case and a tag with no matches; expect matching results and `[]` respectively.
- [x] Check invalid input (400), a missing record (404), duplicate email (409), and listing records for existing and unknown owners (200 and 404).
- [x] Restart the application and confirm created records remain in the database.
