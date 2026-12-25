package io.github.alexszczygielski.argocms;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {
  // keep in sync with compose.yaml; tested by ComposeImageSyncTest
  static final String POSTGRES_IMAGE = "postgres:19-alpine";

  @Bean
  @ServiceConnection
  PostgreSQLContainer postgreSQLContainer() {
    return new PostgreSQLContainer(POSTGRES_IMAGE);
  }
}
