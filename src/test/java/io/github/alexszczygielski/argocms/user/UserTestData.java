package io.github.alexszczygielski.argocms.user;

import org.springframework.jdbc.core.JdbcTemplate;

public class UserTestData {
  public static final String AUTHOR_EMAIL = "author@example.com";
  private static final String AUTHOR_FIRST_NAME = "Ann";
  private static final String AUTHOR_LAST_NAME = "Author";
  private final JdbcTemplate jdbcTemplate;

  public UserTestData(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public void insertAuthor() {
    jdbcTemplate.update(
        "INSERT INTO users (email, first_name, last_name) VALUES (?, ?, ?)",
        AUTHOR_EMAIL,
        AUTHOR_FIRST_NAME,
        AUTHOR_LAST_NAME);
  }
}
