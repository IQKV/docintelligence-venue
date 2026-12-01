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

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link VenueAsset} row model.
 */
class VenueAssetTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var asset = new VenueAsset();
    final var id = UUID.randomUUID();
    final var venueId = UUID.randomUUID();
    final var uploadedBy = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");
    final var updatedAt = Instant.parse("2026-01-02T00:00:00Z");

    // Act
    asset.setId(id);
    asset.setVenueId(venueId);
    asset.setAssetType("PHOTO");
    asset.setPhotoCategory("INTERIOR");
    asset.setDisplayOrder(0);
    asset.setLabel("Main hall");
    asset.setFileName("hall.jpg");
    asset.setContentType("image/jpeg");
    asset.setSizeBytes(1024L);
    asset.setS3Key("docintelligence/tenant/acme/assets/x/hall.jpg");
    asset.setUploadedBy(uploadedBy);
    asset.setStatus(VenueAsset.STATUS_UPLOADED);
    asset.setFailureReason("none");
    asset.setCreatedAt(createdAt);
    asset.setUpdatedAt(updatedAt);

    // Assert
    assertThat(asset.getId()).isEqualTo(id);
    assertThat(asset.getVenueId()).isEqualTo(venueId);
    assertThat(asset.getAssetType()).isEqualTo("PHOTO");
    assertThat(asset.getPhotoCategory()).isEqualTo("INTERIOR");
    assertThat(asset.getDisplayOrder()).isZero();
    assertThat(asset.getLabel()).isEqualTo("Main hall");
    assertThat(asset.getFileName()).isEqualTo("hall.jpg");
    assertThat(asset.getContentType()).isEqualTo("image/jpeg");
    assertThat(asset.getSizeBytes()).isEqualTo(1024L);
    assertThat(asset.getS3Key()).isEqualTo("docintelligence/tenant/acme/assets/x/hall.jpg");
    assertThat(asset.getUploadedBy()).isEqualTo(uploadedBy);
    assertThat(asset.getStatus()).isEqualTo(VenueAsset.STATUS_UPLOADED);
    assertThat(asset.getFailureReason()).isEqualTo("none");
    assertThat(asset.getCreatedAt()).isEqualTo(createdAt);
    assertThat(asset.getUpdatedAt()).isEqualTo(updatedAt);
  }
}
