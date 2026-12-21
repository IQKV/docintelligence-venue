package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link MasterVenueAsset} row model.
 */
class MasterVenueAssetTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var asset = new MasterVenueAsset();
    final var id = UUID.randomUUID();
    final var masterVenueId = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");
    final var updatedAt = Instant.parse("2026-01-02T00:00:00Z");

    // Act
    asset.setId(id);
    asset.setMasterVenueId(masterVenueId);
    asset.setAssetType("PHOTO");
    asset.setPhotoCategory("EXTERIOR");
    asset.setDisplayOrder(1);
    asset.setLabel("Facade");
    asset.setFileName("facade.jpg");
    asset.setContentType("image/jpeg");
    asset.setSizeBytes(2048L);
    asset.setS3Key("docintelligence/master-catalog/venues/x/assets/y/facade.jpg");
    asset.setSourceUrl("https://cdn.example.com/facade.jpg");
    asset.setProvider("example");
    asset.setCreatedAt(createdAt);
    asset.setUpdatedAt(updatedAt);

    // Assert
    assertThat(asset.getId()).isEqualTo(id);
    assertThat(asset.getMasterVenueId()).isEqualTo(masterVenueId);
    assertThat(asset.getAssetType()).isEqualTo("PHOTO");
    assertThat(asset.getPhotoCategory()).isEqualTo("EXTERIOR");
    assertThat(asset.getDisplayOrder()).isEqualTo(1);
    assertThat(asset.getLabel()).isEqualTo("Facade");
    assertThat(asset.getFileName()).isEqualTo("facade.jpg");
    assertThat(asset.getContentType()).isEqualTo("image/jpeg");
    assertThat(asset.getSizeBytes()).isEqualTo(2048L);
    assertThat(asset.getS3Key())
        .isEqualTo("docintelligence/master-catalog/venues/x/assets/y/facade.jpg");
    assertThat(asset.getSourceUrl()).isEqualTo("https://cdn.example.com/facade.jpg");
    assertThat(asset.getProvider()).isEqualTo("example");
    assertThat(asset.getCreatedAt()).isEqualTo(createdAt);
    assertThat(asset.getUpdatedAt()).isEqualTo(updatedAt);
  }
}
