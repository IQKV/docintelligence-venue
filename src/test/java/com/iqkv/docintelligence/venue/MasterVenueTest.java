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

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link MasterVenue} row model.
 */
class MasterVenueTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var venue = new MasterVenue();
    final var id = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");
    final var updatedAt = Instant.parse("2026-01-02T00:00:00Z");

    // Act
    venue.setId(id);
    venue.setName("Grand Hall");
    venue.setAddress("1 Main St");
    venue.setCity("Sofia");
    venue.setLocationLat(new BigDecimal("42.69"));
    venue.setLocationLng(new BigDecimal("23.32"));
    venue.setMetadata("{\"_schema_version\":1}");
    venue.setConfidence(new BigDecimal("0.8"));
    venue.setSource("crawler");
    venue.setPrimaryPhotoUrl("https://cdn.example.com/hall.jpg");
    venue.setEmbedding(new float[] {0.5f, 0.6f});
    venue.setCreatedAt(createdAt);
    venue.setUpdatedAt(updatedAt);

    // Assert
    assertThat(venue.getId()).isEqualTo(id);
    assertThat(venue.getName()).isEqualTo("Grand Hall");
    assertThat(venue.getAddress()).isEqualTo("1 Main St");
    assertThat(venue.getCity()).isEqualTo("Sofia");
    assertThat(venue.getLocationLat()).isEqualByComparingTo("42.69");
    assertThat(venue.getLocationLng()).isEqualByComparingTo("23.32");
    assertThat(venue.getMetadata()).isEqualTo("{\"_schema_version\":1}");
    assertThat(venue.getConfidence()).isEqualByComparingTo("0.8");
    assertThat(venue.getSource()).isEqualTo("crawler");
    assertThat(venue.getPrimaryPhotoUrl()).isEqualTo("https://cdn.example.com/hall.jpg");
    assertThat(venue.getEmbedding()).containsExactly(0.5f, 0.6f);
    assertThat(venue.getCreatedAt()).isEqualTo(createdAt);
    assertThat(venue.getUpdatedAt()).isEqualTo(updatedAt);
  }
}
