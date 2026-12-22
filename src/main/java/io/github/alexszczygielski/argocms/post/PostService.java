package io.github.alexszczygielski.argocms.post;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PostService {
  private final PostRepository postRepository;

  PostService(PostRepository postRepository) {
    this.postRepository = postRepository;
  }

  public Page<PostListItem> findPublished(Pageable pageable) {
    return postRepository
        .findByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED, pageable)
        .map(post ->
            new PostListItem(
                post.getId(),
                post.getTitle(),
                post.getSummary().orElse(null),
                post.getPublishedAt().orElseThrow()));
  }
}
