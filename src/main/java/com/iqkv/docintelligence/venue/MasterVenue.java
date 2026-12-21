package com.iqkv.docintelligence.venue;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * A platform-owned master venue — one row of the {@code public.master_venue} reference dataset.
 *
 * <p>Platform-level data, not tenant-scoped: it lives in the {@code public} schema and is never
 * copied into a tenant schema. {@code metadata} is the raw JSONB canonical metadata document
 * and carries a mandatory {@code _schema_version} key.
 *
 * <p>The table is created and owned by {@code docintelligence-catalog-service}, which owns every
 * migration; {@code docintelligence-master-venue-worker} is its sole writer. This type carries
 * the columns only and never issues DDL.
 */
public class MasterVenue {

  private UUID id;
  private String name;
  private String address;
  private String city;
  private BigDecimal locationLat;
  private BigDecimal locationLng;
  private String metadata;
  private BigDecimal confidence;
  private String source;
  /**
   * Denormalised URL of the first photo (display_order = 0); null when no photos exist.
   */
  private String primaryPhotoUrl;
  /**
   * pgvector embedding of the venue's searchable text fields; null when not yet embedded.
   * Dimension must match the configured Ollama embedding model (nomic-embed-text → 768).
   */
  private float[] embedding;
  private Instant createdAt;
  private Instant updatedAt;

  public UUID getId() {
    return id;
  }

  public void setId(final UUID id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(final String name) {
    this.name = name;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(final String address) {
    this.address = address;
  }

  public String getCity() {
    return city;
  }

  public void setCity(final String city) {
    this.city = city;
  }

  public BigDecimal getLocationLat() {
    return locationLat;
  }

  public void setLocationLat(final BigDecimal locationLat) {
    this.locationLat = locationLat;
  }

  public BigDecimal getLocationLng() {
    return locationLng;
  }

  public void setLocationLng(final BigDecimal locationLng) {
    this.locationLng = locationLng;
  }

  public String getMetadata() {
    return metadata;
  }

  public void setMetadata(final String metadata) {
    this.metadata = metadata;
  }

  public BigDecimal getConfidence() {
    return confidence;
  }

  public void setConfidence(final BigDecimal confidence) {
    this.confidence = confidence;
  }

  public String getSource() {
    return source;
  }

  public void setSource(final String source) {
    this.source = source;
  }

  public String getPrimaryPhotoUrl() {
    return primaryPhotoUrl;
  }

  public void setPrimaryPhotoUrl(final String primaryPhotoUrl) {
    this.primaryPhotoUrl = primaryPhotoUrl;
  }

  public float[] getEmbedding() {
    return embedding;
  }

  public void setEmbedding(final float[] embedding) {
    this.embedding = embedding;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(final Instant createdAt) {
    this.createdAt = createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(final Instant updatedAt) {
    this.updatedAt = updatedAt;
  }
}
