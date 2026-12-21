package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for {@link VenueEmbeddingText}.
 */
class VenueEmbeddingTextTest {

  @Test
  @DisplayName("build(Venue) joins name, address, city and metadata with dots")
  void shouldBuildForVenue() {
    // Arrange
    final var venue = new Venue();
    venue.setName("Grand Hall");
    venue.setAddress("1 Main St");
    venue.setCity("Sofia");
    venue.setMetadata("{\"capacity\":500}");

    // Act / Assert
    assertThat(VenueEmbeddingText.build(venue))
        .isEqualTo("Grand Hall. 1 Main St. Sofia. {\"capacity\":500}");
  }

  @Test
  @DisplayName("build(Venue) returns empty when every part is null")
  void shouldReturnEmptyForEmptyVenue() {
    // Arrange
    final var venue = new Venue();

    // Act / Assert
    assertThat(VenueEmbeddingText.build(venue)).isEmpty();
  }

  @Test
  @DisplayName("build(Venue) ignores blank metadata")
  void shouldIgnoreBlankMetadata() {
    // Arrange
    final var venue = new Venue();
    venue.setName("Grand Hall");
    venue.setMetadata("   ");

    // Act / Assert
    assertThat(VenueEmbeddingText.build(venue)).isEqualTo("Grand Hall.");
  }

  @Test
  @DisplayName("build(MasterVenue) joins name, address, city and metadata with dots")
  void shouldBuildForMasterVenue() {
    // Arrange
    final var venue = new MasterVenue();
    venue.setName("Grand Hall");
    venue.setAddress("1 Main St");
    venue.setCity("Sofia");
    venue.setMetadata("{\"capacity\":500}");

    // Act / Assert
    assertThat(VenueEmbeddingText.build(venue))
        .isEqualTo("Grand Hall. 1 Main St. Sofia. {\"capacity\":500}");
  }

  @Test
  @DisplayName("build(MasterVenue) skips absent parts")
  void shouldSkipAbsentPartsForMasterVenue() {
    // Arrange
    final var venue = new MasterVenue();
    venue.setName("Grand Hall");

    // Act / Assert
    assertThat(VenueEmbeddingText.build(venue)).isEqualTo("Grand Hall.");
  }
}
