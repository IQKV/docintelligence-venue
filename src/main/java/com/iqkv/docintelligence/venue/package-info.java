/*
 * Copyright 2026 iQKV Foundation Team.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/**
 * Shared venue domain model and persistence for the DocIntelligence suite.
 *
 * <p>One flat package for the whole venue bounded context: platform-owned master catalog types
 * and tenant-scoped types live side by side, and the context is carried by the type name rather
 * than by a sub-package. {@code MasterVenue} and its satellites are rows of the platform-level
 * {@code public} reference dataset; the tenant-scoped types ({@code Venue} and its satellites)
 * read and write a tenant schema ({@code t_{tenantKey}}). {@code VenueEmbeddingText} is the one
 * non-row type: the canonical text both a tenant venue and a master venue feed to the embedding
 * model.
 *
 * <h2>Main Components</h2>
 * <ul>
 *   <li>{@code MasterVenue} — one row of {@code public.master_venue}</li>
 *   <li>{@code MasterVenueMapper} and {@code mappers/venue/MasterVenueMapper.xml} — MyBatis reads
 *       and writes for the master catalog tables</li>
 *   <li>{@code MasterVenueAsset} — one asset of a master venue, a row of
 *       {@code public.master_venue_asset}</li>
 *   <li>{@code MasterVenueAssetMapper} and {@code mappers/venue/MasterVenueAssetMapper.xml} —
 *       MyBatis reads and writes for the master venue assets, including the upsert keyed on the
 *       venue and file name that a re-ingested record writes through</li>
 *   <li>{@code MasterVenueExternal} — one provider identity of a master venue, a row of
 *       {@code public.master_venue_external}</li>
 *   <li>{@code MasterVenueExternalMapper} and
 *       {@code mappers/venue/MasterVenueExternalMapper.xml} — MyBatis reads and writes for the
 *       external venue identities, including the upsert that
 *       {@code MasterVenueMapper#upsertWithExternalIdentity} builds on</li>
 *   <li>{@code Venue} — one row of the tenant-scoped {@code venues} table (the tenant-owned
 *       counterpart of {@code MasterVenue}, with an optional {@code masterVenueId} relation key);
 *       {@code VenueMapper} and {@code mappers/venue/VenueMapper.xml} back it</li>
 *   <li>{@code VenueAsset} — one asset of a tenant venue, a row of the tenant-scoped
 *       {@code venue_assets} table (a photo or document uploaded via the two-phase presigned
 *       flow); the tenant counterpart of {@code MasterVenueAsset};
 *       {@code VenueAssetMapper} and {@code mappers/venue/VenueAssetMapper.xml} back it</li>
 *   <li>{@code VenueTextContent} — one chunk of raw or markdown text derived from a source
 *       document (PDF, CSV, notebook, etc.) and associated with a tenant venue; a row of the
 *       tenant-scoped {@code venue_text_contents} table; supports semantic search via a
 *       pgvector {@code embedding} column; {@code VenueTextContentMapper} and
 *       {@code mappers/venue/VenueTextContentMapper.xml} back it</li>
 *   <li>{@code VenueSmartNote} — a user-authored sticky note attached to a tenant venue; a row
 *       of the tenant-scoped {@code venue_smart_notes} table; carries a title, HTML content,
 *       a background colour, a {@code text[]} tags array, the author UUID, an optional link to
 *       a {@code venue_assets} row, a pin flag, and an explicit {@code sort_order};
 *       {@code VenueSmartNoteMapper} and {@code mappers/venue/VenueSmartNoteMapper.xml}
 *       back it</li>
 *   <li>{@code VenueShare} — a collaboration grant on a tenant venue, a row of the
 *       tenant-scoped {@code venue_shares} table; role is {@code ADMIN} or {@code EDITOR}.
 *       In a personal workspace ({@code t_platform}) it is how a non-owner reads the venue;
 *       in an org schema it raises a member above the default read.
 *       {@code VenueShareMapper} and {@code mappers/venue/VenueShareMapper.xml} back it</li>
 *   <li>{@code VenueMetadataChange} — one append-only change of a {@code {group, field}} pair
 *       inside {@code Venue.metadata}; a row of the tenant-scoped
 *       {@code venue_metadata_changes} table. Values are raw JSON. Origin is {@code MANUAL},
 *       {@code ENRICHMENT}, or {@code IMPORT}.
 *       {@code VenueMetadataChangeMapper} and
 *       {@code mappers/venue/VenueMetadataChangeMapper.xml} back it</li>
 *   <li>{@code VenueEmbeddingText} — builds the embedder input from the name, address, city,
 *       and metadata of a {@code Venue} or a {@code MasterVenue}. No table and no mapper; every
 *       producer calls it so the same venue cannot receive two different vectors</li>
 * </ul>
 *
 * <h2>What Stays Out</h2>
 * <p>No Spring beans, no REST resources and no business services. The HTTP surface, the DTO
 * payload shapes and the Liquibase changelogs stay in {@code docintelligence-catalog-service},
 * which owns the DDL for {@code public.master_venue}, {@code public.master_venue_external} and
 * {@code public.master_venue_asset}.
 * Write ownership of
 * {@code public.master_venue}, {@code public.master_venue_alias},
 * {@code public.master_venue_external} and {@code public.master_venue_asset} belongs to
 * {@code docintelligence-master-venue-worker}.
 *
 * <h2>Usage</h2>
 * <p>A plain library for {@code docintelligence-catalog-service},
 * {@code docintelligence-catalog-processing-worker} and
 * {@code docintelligence-master-venue-worker}. MyBatis is an optional dependency — every consumer
 * already provides it — and the mapper XML ships in this jar, where the consumers'
 * existing {@code classpath*:mappers/} scan picks it up without further configuration.
 */
package com.iqkv.docintelligence.venue;
