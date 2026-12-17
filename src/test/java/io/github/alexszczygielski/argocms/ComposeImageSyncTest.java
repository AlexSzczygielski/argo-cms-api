package io.github.alexszczygielski.argocms;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.dataformat.yaml.YAMLMapper;

class ComposeImageSyncTest {
  @Test
  void composeUsesTheSamePostgresImageAsTests() throws IOException {
    JsonNode compose = new YAMLMapper().readTree(Files.readString(Path.of("compose.yaml")));

    assertThat(compose.at("/services/db/image").asString())
        .isEqualTo(TestcontainersConfiguration.POSTGRES_IMAGE);
  }
}
