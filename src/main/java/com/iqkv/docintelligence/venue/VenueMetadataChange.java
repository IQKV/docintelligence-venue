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
import java.util.UUID;

/**
 * One metadata field change event on a tenant venue — a row of the {@code venue_metadata_changes}
 * table in a tenant schema ({@code t_{tenantKey}}).
 *
 * <p>Tenant-scoped data: it lives in the tenant schema, not in {@code public}. The table is
 * created and owned by {@code docintelligence-catalog-service}, which owns every migration.
 * {@code venueId} is an app-level FK to {@code venues(id)}; there is no DB-level FK because the
 * application enforces the constraint and handles cascade deletion via
 * {@link VenueMetadataChangeMapper#deleteByVenueId(UUID)}.
 *
 * <p>{@link Venue#getMetadata()} is a single JSONB document replaced whole, so it carries no
 * field-level provenance. Each row here records one change to a metadata field identified by the
 * {@code {group, field}} pair used by {@code metadata.items}, as an append-only event: the value
 * before ({@link #getOldValue()}) and after ({@link #getNewValue()}), who made the change
 * ({@link #getCreatedBy()}) and when ({@link #getCreatedAt()}). {@code oldValue} is {@code null}
 * on the first set; {@code newValue} is {@code null} when the field is cleared.
 *
 * <p>{@code oldValue} and {@code newValue} are the raw JSON representations of the metadata item
 * value, so the native JSON type (string, number, boolean, array) is preserved. {@link
 * #getChangeSource()} records how the change was made — use the {@code SOURCE_*} constants.
 */
public class VenueMetadataChange {

  /** Direct tenant edit (e.g. the metadata replace endpoint). */
  public static final String SOURCE_MANUAL = "MANUAL";
  /** Applied from an AI enrichment suggestion. */
  public static final String SOURCE_ENRICHMENT = "ENRICHMENT";
  /** Applied by the ingestion / processing pipeline. */
  public static final String SOURCE_IMPORT = "IMPORT";

  private UUID id;
  /**
   * App-level FK to the tenant {@code venues} row; required.
   */
  private UUID venueId;
  /**
   * Metadata item group, e.g. {@code capacity}; {@code null} for a top-level (non-item) field.
   */
  private String fieldGroup;
  /**
   * Metadata item field, e.g. {@code max_total}; required.
   */
  private String fieldName;
  /**
   * Previous value as raw JSONB; {@code null} when the field is set for the first time.
   */
  private String oldValue;
  /**
   * New value as raw JSONB; {@code null} when the field is cleared.
   */
  private String newValue;
  /**
   * How the change was made — one of {@link #SOURCE_MANUAL}, {@link #SOURCE_ENRICHMENT} or
   * {@link #SOURCE_IMPORT}.
   */
  private String changeSource;
  /**
   * UUID of the user who made the change. Set at insert time, never updated.
   */
  private UUID createdBy;
  private Instant createdAt;

  public UUID getId() {
    return id;
  }

  public void setId(final UUID id) {
    this.id = id;
  }

  public UUID getVenueId() {
    return venueId;
  }

  public void setVenueId(final UUID venueId) {
    this.venueId = venueId;
  }

  public String getFieldGroup() {
    return fieldGroup;
  }

  public void setFieldGroup(final String fieldGroup) {
    this.fieldGroup = fieldGroup;
  }

  public String getFieldName() {
    return fieldName;
  }

  public void setFieldName(final String fieldName) {
    this.fieldName = fieldName;
  }

  public String getOldValue() {
    return oldValue;
  }

  public void setOldValue(final String oldValue) {
    this.oldValue = oldValue;
  }

  public String getNewValue() {
    return newValue;
  }

  public void setNewValue(final String newValue) {
    this.newValue = newValue;
  }

  public String getChangeSource() {
    return changeSource;
  }

  public void setChangeSource(final String changeSource) {
    this.changeSource = changeSource;
  }

  public UUID getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(final UUID createdBy) {
    this.createdBy = createdBy;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(final Instant createdAt) {
    this.createdAt = createdAt;
  }
}
