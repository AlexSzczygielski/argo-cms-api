package io.github.alexszczygielski.argocms.post;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.alexszczygielski.argocms.TestcontainersConfiguration;
import io.github.alexszczygielski.argocms.user.UserTestData;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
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
  private UserTestData userTestData;
  private PostTestData postTestData;

  @BeforeEach
  void setUp() {
    userTestData = new UserTestData(jdbcTemplate);
    postTestData = new PostTestData(jdbcTemplate);
    userTestData.insertAuthor();
  }

  private static String januaryFirst() {
    return januaryFirst(2026);
  }

  private static String januaryFirst(int year) {
    return year + "-01-01T10:00:00Z";
  }

  @Test
  void findByStatusOrderByPublishedAtDesc_publishedStatus_returnsOnlyPublishedPosts() {
    postTestData.insertPost(PostStatus.DRAFT, null);
    postTestData.insertPost(PostStatus.PENDING, null);
    postTestData.insertPost(PostStatus.PUBLISHED, januaryFirst());

    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(Post::getStatus)
        .containsExactly(PostStatus.PUBLISHED);
    assertThat(result.getTotalElements()).isEqualTo(1);
  }

  @Test
  void findByStatusOrderByPublishedAtDesc_differentPublishedDates_returnsNewestFirst() {
    List.of(2025, 2024, 2026)
        .forEach(year -> postTestData.insertPost(PostStatus.PUBLISHED, januaryFirst(year)));

    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(0, 10));

    assertThat(result.getContent())
        .extracting(post -> post.getPublishedAt().orElseThrow())
        .hasSize(3)
        .isSortedAccordingTo(Comparator.reverseOrder());
  }

  @Test
  void findByStatusOrderByPublishedAtDesc_morePostsThanPageSize_returnsRequestedPage() {
    int requiredPageSize = 2;
    List.of(2025, 2024, 2026, 2027, 2028)
        .forEach(year -> postTestData.insertPost(PostStatus.PUBLISHED, januaryFirst(year)));

    Page<Post> result =
        postRepository.findByStatusOrderByPublishedAtDesc(
            PostStatus.PUBLISHED, PageRequest.of(1, requiredPageSize));

    assertThat(result.getContent())
        .extracting(post -> post.getPublishedAt().orElseThrow())
        .containsExactly(Instant.parse(januaryFirst(2026)), Instant.parse(januaryFirst(2025)));
    assertThat(result.getTotalElements()).isEqualTo(5);
    assertThat(result.getTotalPages()).isEqualTo(3);
  }

  @Test
  void findByIdAndStatus_differentStatus_returnsEmpty() {
    PostStatus requestedStatus = PostStatus.PUBLISHED;
    PostStatus differentStatus = PostStatus.DRAFT;
    postTestData.insertPost(requestedStatus, januaryFirst());
    long differentStatusPostId = postTestData.insertPost(differentStatus, null);

    Optional<Post> result =
        postRepository.findByIdAndStatus(differentStatusPostId, requestedStatus);

    assertThat(result).isEmpty();
  }

  @Test
  void findByIdAndStatus_missingPost_returnsEmpty() {
    long insertedPostId = postTestData.insertPost(PostStatus.PUBLISHED, januaryFirst());

    Optional<Post> result =
        postRepository.findByIdAndStatus(insertedPostId + 1, PostStatus.PUBLISHED);

    assertThat(result).isEmpty();
  }

  @ParameterizedTest
  @EnumSource
  void findByIdAndStatus_matchingStatus_returnsPost(PostStatus requestedStatus) {
    long postId =
        postTestData.insertPost(
            requestedStatus, (requestedStatus == PostStatus.PUBLISHED ? januaryFirst() : null));

    Optional<Post> result = postRepository.findByIdAndStatus(postId, requestedStatus);

    assertThat(result)
        .get()
        .extracting(Post::getId, Post::getStatus)
        .containsExactly(postId, requestedStatus);
  }

  @ParameterizedTest
  @EnumSource
  void findAll_anyStatus_returnsPostWithThatStatus(PostStatus status) {
    postTestData.insertPost(status, (status == PostStatus.PUBLISHED ? januaryFirst(2025) : null));

    List<Post> result = postRepository.findAll();

    assertThat(result).extracting(Post::getStatus).containsExactly(status);
  }
}
