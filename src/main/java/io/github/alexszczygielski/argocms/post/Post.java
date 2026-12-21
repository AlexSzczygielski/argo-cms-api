package io.github.alexszczygielski.argocms.post;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.Optional;

@Entity
@Table(name = "posts")
class Post {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long authorId;
  private String title;
  private String summary;
  private String content;

  @Enumerated(EnumType.STRING)
  private PostStatus status;

  private Instant createdAt;
  private Instant publishedAt;
  private Instant updatedAt;

  public Long getId() {
    return id;
  }

  public Long getAuthorId() {
    return authorId;
  }

  public String getTitle() {
    return title;
  }

  public Optional<String> getSummary() {
    return Optional.ofNullable(summary);
  }

  public Optional<String> getContent() {
    return Optional.ofNullable(content);
  }

  public PostStatus getStatus() {
    return status;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Optional<Instant> getPublishedAt() {
    return Optional.ofNullable(publishedAt);
  }

  public Optional<Instant> getUpdatedAt() {
    return Optional.ofNullable(updatedAt);
  }
}
