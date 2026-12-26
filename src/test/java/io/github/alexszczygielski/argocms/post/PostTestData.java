package io.github.alexszczygielski.argocms.post;

import io.github.alexszczygielski.argocms.user.UserTestData;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;

class PostTestData {
  private final JdbcTemplate jdbcTemplate;

  PostTestData(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  long insertPost(PostStatus status, String publishedAt) {
    return insertPost("Some title", status, publishedAt);
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  long insertPost(String title, PostStatus status, String publishedAt) {
    return insertPost(UserTestData.AUTHOR_EMAIL, title, status, publishedAt);
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  private long insertPost(String email, String title, PostStatus status, String publishedAt) {
    return Objects.requireNonNull(
        jdbcTemplate.queryForObject(
            """
            INSERT INTO posts (author_id, title, status, published_at)
            VALUES ((SELECT id FROM users WHERE email = ?), ?, ?, ?::timestamptz)
            RETURNING id
            """,
            Long.class,
            email,
            title,
            status.name(),
            publishedAt));
  }
}
