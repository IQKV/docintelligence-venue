package com.iqkv.docintelligence.venue;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Happy-path tests for the {@link MasterVenueExternal} row model.
 */
class MasterVenueExternalTest {

  @Test
  @DisplayName("getters return the values written through setters")
  void shouldGetAndSetAllFields() {
    // Arrange
    final var external = new MasterVenueExternal();
    final var id = UUID.randomUUID();
    final var masterVenueId = UUID.randomUUID();
    final var crawledAt = Instant.parse("2026-01-01T00:00:00Z");

    // Act
    external.setId(id);
    external.setMasterVenueId(masterVenueId);
    external.setProvider("example");
    external.setProviderExternalId("example:venue:123");
    external.setRawPayload("{\"id\":123}");
    external.setConfidence(new BigDecimal("0.7"));
    external.setCrawledAt(crawledAt);

    // Assert
    assertThat(external.getId()).isEqualTo(id);
    assertThat(external.getMasterVenueId()).isEqualTo(masterVenueId);
    assertThat(external.getProvider()).isEqualTo("example");
    assertThat(external.getProviderExternalId()).isEqualTo("example:venue:123");
    assertThat(external.getRawPayload()).isEqualTo("{\"id\":123}");
    assertThat(external.getConfidence()).isEqualByComparingTo("0.7");
    assertThat(external.getCrawledAt()).isEqualTo(crawledAt);
  }
}
