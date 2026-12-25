package io.github.alexszczygielski.argocms.post;

import io.github.alexszczygielski.argocms.TestcontainersConfiguration;
import io.github.alexszczygielski.argocms.user.UserTestData;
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
  private UserTestData userTestData;
  private PostTestData postTestData;

  private void cleanDatabase() {
    // posts first: they reference users
    jdbcTemplate.update("DELETE FROM posts");
    jdbcTemplate.update("DELETE FROM users");
  }

  @BeforeEach
  void setUp() {
    userTestData = new UserTestData(jdbcTemplate);
    postTestData = new PostTestData(jdbcTemplate);
    cleanDatabase();
  }

  @Test
  void listPosts_publishedAndDraftPosts_returnsOnlyPublished() {
    String expectedTitle = "test title";
    userTestData.insertAuthor();
    postTestData.insertPost(expectedTitle, PostStatus.PUBLISHED, "2026-01-01T10:00:00Z");
    postTestData.insertPost("draft title", PostStatus.DRAFT, null);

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
