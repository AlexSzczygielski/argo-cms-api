package io.github.alexszczygielski.argocms.post;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

interface PostRepository extends JpaRepository<Post, Long> {
  Page<Post> findByStatusOrderByPublishedAtDesc(PostStatus status, Pageable pageable);

  Optional<Post> findByIdAndStatus(long id, PostStatus status);
}
