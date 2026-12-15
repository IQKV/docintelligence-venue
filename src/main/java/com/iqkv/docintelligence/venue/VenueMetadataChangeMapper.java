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

package com.iqkv.docintelligence.venue;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * Tenant venue metadata change history reads and writes against the
 * {@code venue_metadata_changes} table in a tenant schema ({@code t_{tenantKey}}).
 *
 * <p>Statements are unqualified by schema — the {@code MyBatisSchemaInterceptor} in each consuming
 * service sets {@code search_path} to {@code t_{tenantKey}, public} before every statement, so
 * {@code venue_metadata_changes} resolves to the active tenant schema.
 * {@code created_at} is maintained by the database.
 *
 * <p>The matching statements live in {@code mappers/venue/VenueMetadataChangeMapper.xml}, which
 * ships inside this artifact; consumers pick it up through their existing
 * {@code classpath*:mappers/} scan.
 */
@Mapper
public interface VenueMetadataChangeMapper {

  /**
   * Appends one metadata field change event. The caller must set {@code id} on the entity before
   * calling this method. {@code venueId}, {@code fieldName} and {@code createdBy} are required;
   * {@code oldValue} and {@code newValue} are optional raw JSONB.
   *
   * @param change the change event to insert
   */
  void insert(VenueMetadataChange change);

  /**
   * The full change history of one metadata field on one venue, ordered by {@code created_at}
   * descending (most recent change first). The field is matched by {@code fieldName} — the
   * metadata item {@code field}. Never {@code null}; an unknown venue or field with no changes
   * yields an empty list.
   *
   * @param venueId   the venue whose field history to return
   * @param fieldName the metadata item field, e.g. {@code max_total}
   * @return the field's change events, most recent first
   */
  List<VenueMetadataChange> findByVenueAndField(@Param("venueId") UUID venueId,
                                                @Param("fieldName") String fieldName);

  /**
   * The change history of one metadata field on one venue within a {@code created_at} window,
   * ordered by {@code created_at} descending (most recent change first).
   *
   * <p>Both bounds are inclusive; a {@code null} bound drops that side of the filter, so pass
   * {@code null} for {@code from} or {@code to} to leave the range open on that end. Never
   * {@code null}; an empty window yields an empty list.
   *
   * @param venueId   the venue whose field history to return
   * @param fieldName the metadata item field, e.g. {@code max_total}
   * @param from      inclusive lower bound on {@code created_at}; nullable
   * @param to        inclusive upper bound on {@code created_at}; nullable
   * @return the field's change events in the window, most recent first
   */
  List<VenueMetadataChange> findByVenueAndFieldBetween(@Param("venueId") UUID venueId,
                                                       @Param("fieldName") String fieldName,
                                                       @Param("from") Instant from,
                                                       @Param("to") Instant to);

  /**
   * The most recent change of one metadata field on one venue, or {@link Optional#empty()} when
   * the field has never been changed. Useful for reading a field's current provenance and for
   * seeding {@code oldValue} when the caller does not already hold the previous value.
   *
   * @param venueId   the venue holding the field
   * @param fieldName the metadata item field, e.g. {@code max_total}
   * @return the field's latest change, or empty
   */
  Optional<VenueMetadataChange> findLatestByVenueAndField(@Param("venueId") UUID venueId,
                                                          @Param("fieldName") String fieldName);

  /**
   * The full change feed of one venue across every field, ordered by {@code created_at} descending
   * (most recent change first). Paginated — pair with {@link #countByVenueId(UUID)}. Never
   * {@code null}; a venue with no changes yields an empty list.
   *
   * @param venueId the venue whose feed to return
   * @param limit   maximum number of rows to return
   * @param offset  zero-based row offset
   * @return the venue's change events, most recent first
   */
  List<VenueMetadataChange> findByVenueId(@Param("venueId") UUID venueId,
                                          @Param("limit") int limit,
                                          @Param("offset") int offset);

  /**
   * Counts the rows {@link #findByVenueId(UUID, int, int)} would return.
   *
   * @param venueId the venue
   * @return total number of changes recorded for the venue
   */
  long countByVenueId(@Param("venueId") UUID venueId);

  /**
   * Every change of the metadata fields belonging to one group (e.g. {@code capacity}),
   * ordered by {@code created_at} descending. Paginated — pair with
   * {@link #countByVenueAndGroup(UUID, String)}. Never {@code null}.
   *
   * @param venueId    the venue whose group history to return
   * @param fieldGroup the metadata item group, e.g. {@code capacity}
   * @param limit      maximum number of rows to return
   * @param offset     zero-based row offset
   * @return the group's change events, most recent first
   */
  List<VenueMetadataChange> findByVenueAndGroup(@Param("venueId") UUID venueId,
                                                @Param("fieldGroup") String fieldGroup,
                                                @Param("limit") int limit,
                                                @Param("offset") int offset);

  /**
   * Counts the rows {@link #findByVenueAndGroup(UUID, String, int, int)} would return.
   *
   * @param venueId    the venue
   * @param fieldGroup the metadata item group
   * @return total number of changes recorded for the venue's group
   */
  long countByVenueAndGroup(@Param("venueId") UUID venueId,
                            @Param("fieldGroup") String fieldGroup);

  /**
   * Every change made by one user across all venues, ordered by {@code created_at} descending.
   * Provides the "who changed what" view of the provenance history. Paginated — pair with
   * {@link #countByCreatedBy(UUID)}. Never {@code null}; an unknown user yields an empty list.
   *
   * @param createdBy the author — matches the {@code created_by} column
   * @param limit     maximum number of rows to return
   * @param offset    zero-based row offset
   * @return the user's change events, most recent first
   */
  List<VenueMetadataChange> findByCreatedBy(@Param("createdBy") UUID createdBy,
                                            @Param("limit") int limit,
                                            @Param("offset") int offset);

  /**
   * Counts the rows {@link #findByCreatedBy(UUID, int, int)} would return.
   *
   * @param createdBy the author
   * @return total number of changes recorded for the user
   */
  long countByCreatedBy(@Param("createdBy") UUID createdBy);

  /**
   * Multi-filter provenance search across the tenant's change history, ordered by
   * {@code created_at} descending (most recent change first).
   *
   * <p>Every filter is optional and combined with {@code AND}: a {@code null} value drops that
   * predicate (blank/empty string drops the string filters). The {@code created_at} window is
   * inclusive on both ends; a {@code null} bound leaves that side open. Passing all {@code null}
   * filters returns the whole tenant history. Paginated — pair with
   * {@link #countSearch(String, String, String, UUID, UUID, Instant, Instant)}.
   *
   * @param fieldGroup   restrict to one metadata item group; nullable
   * @param fieldName    restrict to one metadata item field; nullable
   * @param changeSource restrict to one origin — {@link VenueMetadataChange#SOURCE_MANUAL},
   *                     {@link VenueMetadataChange#SOURCE_ENRICHMENT} or
   *                     {@link VenueMetadataChange#SOURCE_IMPORT}; nullable
   * @param createdBy    restrict to one author; nullable
   * @param venueId      restrict to one venue; nullable
   * @param from         inclusive lower bound on {@code created_at}; nullable
   * @param to           inclusive upper bound on {@code created_at}; nullable
   * @param limit        maximum number of rows to return
   * @param offset       zero-based row offset
   * @return matching change events, most recent first
   */
  List<VenueMetadataChange> search(@Param("fieldGroup") String fieldGroup,
                                   @Param("fieldName") String fieldName,
                                   @Param("changeSource") String changeSource,
                                   @Param("createdBy") UUID createdBy,
                                   @Param("venueId") UUID venueId,
                                   @Param("from") Instant from,
                                   @Param("to") Instant to,
                                   @Param("limit") int limit,
                                   @Param("offset") int offset);

  /**
   * Counts the rows
   * {@link #search(String, String, String, UUID, UUID, Instant, Instant, int, int)} would return
   * for the same filters.
   *
   * @param fieldGroup   restrict to one metadata item group; nullable
   * @param fieldName    restrict to one metadata item field; nullable
   * @param changeSource restrict to one origin; nullable
   * @param createdBy    restrict to one author; nullable
   * @param venueId      restrict to one venue; nullable
   * @param from         inclusive lower bound on {@code created_at}; nullable
   * @param to           inclusive upper bound on {@code created_at}; nullable
   * @return total number of matching change events
   */
  long countSearch(@Param("fieldGroup") String fieldGroup,
                   @Param("fieldName") String fieldName,
                   @Param("changeSource") String changeSource,
                   @Param("createdBy") UUID createdBy,
                   @Param("venueId") UUID venueId,
                   @Param("from") Instant from,
                   @Param("to") Instant to);

  /**
   * Permanently removes every change event of one venue. Called when the venue itself is deleted
   * so no orphan history rows remain. A no-op when the venue has no events.
   *
   * @param venueId the venue whose history to remove
   */
  void deleteByVenueId(@Param("venueId") UUID venueId);
}
