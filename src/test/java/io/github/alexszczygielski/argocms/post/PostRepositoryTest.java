package io.github.alexszczygielski.argocms.post;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.alexszczygielski.argocms.TestcontainersConfiguration;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
class PostRepositoryTest {
  @Autowired private PostRepository postRepository;
  @Autowired private JdbcTemplate jdbcTemplate;

  @BeforeEach
  void insertAuthor() {
    jdbcTemplate.update(
        "INSERT INTO users (email, first_name, last_name) VALUES ('author@example.com', 'Ann', 'Author')");
  }

  private void insertPost(PostStatus status, String publishedAt) {
    jdbcTemplate.update(
        """
        INSERT INTO posts (author_id, title, status, published_at)
        VALUES ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', ?, ?::timestamptz)
        """,
        status.name(),
        publishedAt);
  }

  @Test
  void findByStatusOrderByPublishedAtDesc_publishedStatus_returnsOnlyPublishedPosts() {
    insertPost(PostStatus.DRAFT, null);
    insertPost(PostStatus.PENDING, null);
    insertPost(PostStatus.PUBLISHED, "2026-01-01T10:00:00Z");

    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(Post::getStatus)
        .containsExactly(PostStatus.PUBLISHED);
  }

  @Test
  void findByStatusOrderByPublishedAtDesc_differentPublishedDates_returnsNewestFirst() {
    List.of("2025-01-01T10:00:00Z", "2024-01-01T10:00:00Z", "2026-01-01T10:00:00Z")
        .forEach(date -> insertPost(PostStatus.PUBLISHED, date));

    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(post -> post.getPublishedAt().orElseThrow())
        .hasSize(3)
        .isSortedAccordingTo(Comparator.reverseOrder());
  }
}
