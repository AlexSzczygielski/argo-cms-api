package io.github.alexszczygielski.argocms.post;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

@JsonTest
class PostListItemJsonTest {
  @Autowired private JacksonTester<PostListItem> json;

  private static PostListItem createPostListItem() {
    return new PostListItem(
        7L,
        "Some title",
        "Some summary",
        Instant.parse("2026-01-01T10:00:00Z"),
        new PostListItem.Author("Ann Author"));
  }

  @Test
  void write_postListItem_matchesExpectedJson() throws IOException {
    PostListItem postListItem = createPostListItem();

    assertThat(json.write(postListItem)).isStrictlyEqualToJson("post-list-item.json");
  }
}
