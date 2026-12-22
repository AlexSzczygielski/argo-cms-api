package io.github.alexszczygielski.argocms.post;

import java.time.Instant;

public record PostListItem(
    Long id, String title, String summary, Instant publishedAt, Author author) {
  public record Author(String name) {}
}
