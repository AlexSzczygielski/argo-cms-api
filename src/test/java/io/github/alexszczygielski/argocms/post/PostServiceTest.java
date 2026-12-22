package io.github.alexszczygielski.argocms.post;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {
  @Mock private PostRepository postRepository;
  @InjectMocks private PostService postService;

  private final PostListItem expected =
      new PostListItem(1L, "Some title", "Some summary", Instant.parse("2026-01-01T10:00:00Z"));

  @Test
  void findPublished_publishedPost_returnsPostListItem() {
    Pageable pageable = PageRequest.of(1, 10);
    Post post = mock(Post.class);
    when(post.getId()).thenReturn(expected.id());
    when(post.getTitle()).thenReturn(expected.title());
    when(post.getSummary()).thenReturn(Optional.of(expected.summary()));
    when(post.getPublishedAt()).thenReturn(Optional.of(expected.publishedAt()));

    when(postRepository.findByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED, pageable))
        .thenReturn(new PageImpl<>(List.of(post)));

    Page<PostListItem> result = postService.findPublished(pageable);

    assertThat(result.getContent()).containsExactly(expected);
  }

  @Test
  void findPublished_postWithoutSummary_returnsNullSummary() {
    Pageable pageable = PageRequest.of(1, 10);
    Post post = mock(Post.class);
    when(post.getSummary()).thenReturn(Optional.empty());
    when(post.getPublishedAt()).thenReturn(Optional.of(expected.publishedAt()));

    when(postRepository.findByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED, pageable))
        .thenReturn(new PageImpl<>(List.of(post)));

    Page<PostListItem> result = postService.findPublished(pageable);

    assertThat(result.getContent())
        .hasSize(1)
        .extracting(PostListItem::summary)
        .containsOnlyNulls();
  }
}
