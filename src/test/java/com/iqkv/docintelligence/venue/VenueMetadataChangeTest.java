package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link VenueMetadataChange} row model.
 */
class VenueMetadataChangeTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var change = new VenueMetadataChange();
    final var id = UUID.randomUUID();
    final var venueId = UUID.randomUUID();
    final var createdBy = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");

    // Act
    change.setId(id);
    change.setVenueId(venueId);
    change.setFieldGroup("capacity");
    change.setFieldName("max_total");
    change.setOldValue("120");
    change.setNewValue("240");
    change.setChangeSource(VenueMetadataChange.SOURCE_MANUAL);
    change.setCreatedBy(createdBy);
    change.setCreatedAt(createdAt);

    // Assert
    assertThat(change.getId()).isEqualTo(id);
    assertThat(change.getVenueId()).isEqualTo(venueId);
    assertThat(change.getFieldGroup()).isEqualTo("capacity");
    assertThat(change.getFieldName()).isEqualTo("max_total");
    assertThat(change.getOldValue()).isEqualTo("120");
    assertThat(change.getNewValue()).isEqualTo("240");
    assertThat(change.getChangeSource()).isEqualTo(VenueMetadataChange.SOURCE_MANUAL);
    assertThat(change.getCreatedBy()).isEqualTo(createdBy);
    assertThat(change.getCreatedAt()).isEqualTo(createdAt);
  }
}
