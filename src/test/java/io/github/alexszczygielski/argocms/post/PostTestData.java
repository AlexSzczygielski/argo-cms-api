package io.github.alexszczygielski.argocms.post;

import io.github.alexszczygielski.argocms.user.UserTestData;
import org.springframework.jdbc.core.JdbcTemplate;

class PostTestData {
  private final JdbcTemplate jdbcTemplate;

  PostTestData(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  void insertPost(PostStatus status, String publishedAt) {
    insertPost("Some title", status, publishedAt);
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  void insertPost(String title, PostStatus status, String publishedAt) {
    insertPost(UserTestData.AUTHOR_EMAIL, title, status, publishedAt);
  }

  /** Insert the author with {@link UserTestData#insertAuthor()} first. */
  private void insertPost(String email, String title, PostStatus status, String publishedAt) {
    jdbcTemplate.update(
        """
        INSERT INTO posts (author_id, title, status, published_at)
        VALUES ((SELECT id FROM users WHERE email = ?), ?, ?, ?::timestamptz)
        """,
        email,
        title,
        status.name(),
        publishedAt);
  }
}
