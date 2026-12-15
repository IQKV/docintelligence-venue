# Document Intelligence Venue 📍

Shared venue domain model and MyBatis persistence for the DocIntelligence suite. One library, consumed by every service that reads or writes the venue tables.

## About

The suite used to carry its own copy of the venue model in each service. This artifact replaces those copies:

- **One flat package** — `com.iqkv.docintelligence.venue`. The bounded context is carried by the type name, not by a sub-package. `MasterVenue` and its satellites are platform-owned reference data in `public`. `Venue` and its satellites read and write a `t_{tenantKey}` schema.
- **Model and persistence together** — each mapper interface and its XML ship in the same jar, so a statement and the type it maps can never drift apart. `VenueEmbeddingText` is the one non-row type: the canonical text both a tenant venue and a master venue feed to the embedding model.
- **No services, no beans** — no HTTP surface, no business logic, no DDL. `docintelligence-catalog-service` owns every migration. `docintelligence-master-venue-worker` is the sole writer of `public.master_venue*`.
- **Drop-in for consumers** — MyBatis is an `optional` dependency and the mapper XML is resolved by the consumers' existing `classpath*:mappers/` scan, so no configuration change is needed to pick it up.

## Domain model

Platform mappers name the `public` schema. Tenant mappers leave the table unqualified: each consumer's `MyBatisSchemaInterceptor` sets `search_path` to `t_{tenantKey}, public` before the statement. A tenant statement prefixed with `public.` would read the master catalog.

### Platform (`public`)

| Type                  | Table                          | Role                                                                                                                                                            |
| --------------------- | ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `MasterVenue`         | `public.master_venue`          | Canonical venue. JSONB `metadata` (mandatory `_schema_version`), denormalised `primary_photo_url`, pgvector `embedding` (768, nomic-embed-text).                |
| `MasterVenueAsset`    | `public.master_venue_asset`    | Photo or file of a master venue. Unique on `(master_venue_id, file_name)`; re-ingest upserts through that key.                                                  |
| `MasterVenueExternal` | `public.master_venue_external` | Provider identity. Unique on `(provider, provider_external_id)`. `MasterVenueMapper.upsertWithExternalIdentity` writes the venue and this row in one statement. |

`docintelligence-master-venue-worker` is the sole writer. A read-only consumer must not call the insert, update, delete, or upsert methods. There is no alias type in this library; `public.master_venue_alias` is still owned by that worker.

### Tenant (`t_{tenantKey}`)

| Type                  | Table                    | Role                                                                                                                                                                                                                   |
| --------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Venue`               | `venues`                 | Tenant venue. Mirrors the master columns, plus `description`, `created_by`, `visibility` (`PUBLIC` / `PRIVATE`), and an optional app-level `master_venue_id` (no cross-schema foreign key).                            |
| `VenueAsset`          | `venue_assets`           | Upload through the presigned flow. `venue_id` may be null until the processing worker links it. Status runs `UPLOADED` → `PARSING` → `EXTRACTED` or `FAILED`. Deleting the venue cascades.                             |
| `VenueTextContent`    | `venue_text_contents`    | Text chunk extracted from a source document. Optional venue and source-asset links, pgvector `embedding` of `content`.                                                                                                 |
| `VenueSmartNote`      | `venue_smart_notes`      | Sticky note: HTML body, colour, `text[]` tags, pin, sort order, optional asset link. HTML is stored as produced; consumers sanitise before rendering.                                                                  |
| `VenueShare`          | `venue_shares`           | Grant of `ADMIN` or `EDITOR` on a venue. Access control for the personal workspace (`t_platform`); in an org schema it raises a member above the default read. No `updated_at` — role changes go through `updateRole`. |
| `VenueMetadataChange` | `venue_metadata_changes` | Append-only history of one `{group, field}` change inside `Venue.metadata`. Values are raw JSON. Source is `MANUAL`, `ENRICHMENT`, or `IMPORT`. Deleted with the venue at the application layer.                       |

`Venue.visibility` defaults to `PUBLIC` for an org tenant and `PRIVATE` for a personal workspace. In `t_platform`, `created_by` is the owner: catalog search for one user goes through `VenueMapper.searchPersonal` (owned or shared), and a single-row read that also checks the grant is `findByIdForUser`. Org search is `searchOrg`, which can restrict to `PUBLIC`.

## Consumers

| Service                                     | Use                                                                             |
| ------------------------------------------- | ------------------------------------------------------------------------------- |
| `docintelligence-master-venue-worker`       | Sole writer of `public.master_venue*`                                           |
| `docintelligence-catalog-service`           | Admin and tenant HTTP surface; owns every migration                             |
| `docintelligence-catalog-processing-worker` | Tenant extraction, asset and text linking, catalog matching, embedding backfill |

A change to a shared type compiles in all three at once.

## Quick Links

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)

## Tech Stack

- Java 25
- `com.iqkv:foundation-mybatis-util` (JSONB, vector, `text[]` and UUID type handlers)
- MyBatis (`optional` runtime — every consumer already provides it)
- Maven 3.9+

## Development

```bash
# Build, Checkstyle, and tests (coverage gate disabled by default)
./mvnw verify

# Include JaCoCo coverage gates (≥ 90% instruction, line, and branch)
./mvnw verify -Djacoco.skip=false
```
