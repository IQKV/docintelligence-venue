package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link VenueSmartNote} row model.
 */
class VenueSmartNoteTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var note = new VenueSmartNote();
    final var id = UUID.randomUUID();
    final var venueId = UUID.randomUUID();
    final var authorId = UUID.randomUUID();
    final var linkedAssetId = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");
    final var updatedAt = Instant.parse("2026-01-02T00:00:00Z");

    // Act
    note.setId(id);
    note.setVenueId(venueId);
    note.setTitle("Follow up");
    note.setContent("<p>Call the client</p>");
    note.setColor("#fff9c4");
    note.setTags(List.of("sales", "urgent"));
    note.setAuthorId(authorId);
    note.setLinkedAssetId(linkedAssetId);
    note.setSortOrder(3);
    note.setPinned(true);
    note.setCreatedAt(createdAt);
    note.setUpdatedAt(updatedAt);

    // Assert
    assertThat(note.getId()).isEqualTo(id);
    assertThat(note.getVenueId()).isEqualTo(venueId);
    assertThat(note.getTitle()).isEqualTo("Follow up");
    assertThat(note.getContent()).isEqualTo("<p>Call the client</p>");
    assertThat(note.getColor()).isEqualTo("#fff9c4");
    assertThat(note.getTags()).containsExactly("sales", "urgent");
    assertThat(note.getAuthorId()).isEqualTo(authorId);
    assertThat(note.getLinkedAssetId()).isEqualTo(linkedAssetId);
    assertThat(note.getSortOrder()).isEqualTo(3);
    assertThat(note.isPinned()).isTrue();
    assertThat(note.getCreatedAt()).isEqualTo(createdAt);
    assertThat(note.getUpdatedAt()).isEqualTo(updatedAt);
  }
}
