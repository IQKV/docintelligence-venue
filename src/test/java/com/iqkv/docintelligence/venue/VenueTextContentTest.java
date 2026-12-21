package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link VenueTextContent} row model.
 */
class VenueTextContentTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var content = new VenueTextContent();
    final var id = UUID.randomUUID();
    final var venueId = UUID.randomUUID();
    final var sourceAssetId = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");
    final var updatedAt = Instant.parse("2026-01-02T00:00:00Z");

    // Act
    content.setId(id);
    content.setVenueId(venueId);
    content.setSourceAssetId(sourceAssetId);
    content.setLabel("venue-menu.pdf");
    content.setContent("Sample menu text");
    content.setEmbedding(new float[] {0.3f, 0.4f});
    content.setCreatedAt(createdAt);
    content.setUpdatedAt(updatedAt);

    // Assert
    assertThat(content.getId()).isEqualTo(id);
    assertThat(content.getVenueId()).isEqualTo(venueId);
    assertThat(content.getSourceAssetId()).isEqualTo(sourceAssetId);
    assertThat(content.getLabel()).isEqualTo("venue-menu.pdf");
    assertThat(content.getContent()).isEqualTo("Sample menu text");
    assertThat(content.getEmbedding()).containsExactly(0.3f, 0.4f);
    assertThat(content.getCreatedAt()).isEqualTo(createdAt);
    assertThat(content.getUpdatedAt()).isEqualTo(updatedAt);
  }
}
