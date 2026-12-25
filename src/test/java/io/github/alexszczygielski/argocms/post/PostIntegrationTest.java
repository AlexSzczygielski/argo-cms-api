package io.github.alexszczygielski.argocms.post;

import io.github.alexszczygielski.argocms.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@Import(TestcontainersConfiguration.class)
class PostIntegrationTest {
  @Autowired private RestTestClient restTestClient;
  @Autowired private JdbcTemplate jdbcTemplate;

  @BeforeEach
  void cleanDatabase() {
    jdbcTemplate.update("DELETE FROM posts");
    jdbcTemplate.update("DELETE FROM users");
  }

  private void insertAuthor() {
    jdbcTemplate.update(
        "INSERT INTO users (email, first_name, last_name) VALUES ('author@example.com', 'Ann', 'Author')");
  }

  private void insertPost(String title, PostStatus status, String publishedAt) {
    jdbcTemplate.update(
        """
        INSERT INTO posts (author_id, title, status, published_at)
        VALUES ((SELECT id FROM users WHERE email = 'author@example.com'), ?, ?, ?::timestamptz)
        """,
        title,
        status.name(),
        publishedAt);
  }

  @Test
  void listPosts_publishedAndDraftPosts_returnsOnlyPublished() {
    String expectedTitle = "test title";
    insertAuthor();
    insertPost(expectedTitle, PostStatus.PUBLISHED, "2026-01-01T10:00:00Z");
    insertPost("draft title", PostStatus.DRAFT, null);

    restTestClient
        .get()
        .uri("/api/posts")
        .exchange()
        .expectStatus()
        .isOk()
        .expectBody()
        .jsonPath("$.content[0].title")
        .isEqualTo(expectedTitle)
        .jsonPath("$.page.totalElements")
        .isEqualTo(1);
  }
}
