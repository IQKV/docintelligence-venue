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
 * Happy-path tests for the {@link VenueShare} row model.
 */
class VenueShareTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var share = new VenueShare();
    final var id = UUID.randomUUID();
    final var venueId = UUID.randomUUID();
    final var sharedWithUserId = UUID.randomUUID();
    final var grantedBy = UUID.randomUUID();
    final var createdAt = Instant.parse("2026-01-01T00:00:00Z");

    // Act
    share.setId(id);
    share.setVenueId(venueId);
    share.setSharedWithUserId(sharedWithUserId);
    share.setRole(VenueShare.ROLE_EDITOR);
    share.setGrantedBy(grantedBy);
    share.setCreatedAt(createdAt);

    // Assert
    assertThat(share.getId()).isEqualTo(id);
    assertThat(share.getVenueId()).isEqualTo(venueId);
    assertThat(share.getSharedWithUserId()).isEqualTo(sharedWithUserId);
    assertThat(share.getRole()).isEqualTo(VenueShare.ROLE_EDITOR);
    assertThat(share.getGrantedBy()).isEqualTo(grantedBy);
    assertThat(share.getCreatedAt()).isEqualTo(createdAt);
  }
}
