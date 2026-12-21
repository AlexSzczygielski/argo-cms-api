package io.github.alexszczygielski.argocms.post;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.alexszczygielski.argocms.TestcontainersConfiguration;
import java.util.Comparator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
class PostRepositoryTest {
  @Autowired private PostRepository postRepository;

  @Test
  @Sql(
      statements = {
        "INSERT INTO users (email, first_name, last_name) VALUES ('author@example.com', 'Ann', 'Author')",
        """
        INSERT INTO posts (author_id, title, status, published_at)
        VALUES ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'DRAFT', NULL),
               ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'PENDING', NULL),
               ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'PUBLISHED', '2026-01-01T10:00:00Z');
        """
      })
  void findByStatusOrderByPublishedAtDesc_publishedStatus_returnsOnlyPublishedPosts() {
    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(Post::getStatus)
        .containsExactly(PostStatus.PUBLISHED);
  }

  @Test
  @Sql(
      statements = {
        "INSERT INTO users (email, first_name, last_name) VALUES ('author@example.com', 'Ann', 'Author')",
        """
        INSERT INTO posts (author_id, title, status, published_at)
        VALUES ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'PUBLISHED', '2025-01-01T10:00:00Z'),
               ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'PUBLISHED', '2024-01-01T10:00:00Z'),
               ((SELECT id FROM users WHERE email = 'author@example.com'), 'Some title', 'PUBLISHED', '2026-01-01T10:00:00Z');
        """
      })
  void findByStatusOrderByPublishedAtDesc_differentPublishedDates_returnsNewestFirst() {
    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(post -> post.getPublishedAt().orElseThrow())
        .hasSize(3)
        .isSortedAccordingTo(Comparator.reverseOrder());
  }
}
