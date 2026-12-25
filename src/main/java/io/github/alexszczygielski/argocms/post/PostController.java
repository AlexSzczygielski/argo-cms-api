package io.github.alexszczygielski.argocms.post;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
class PostController {
  private final PostService postService;

  PostController(PostService postService) {
    this.postService = postService;
  }

  @GetMapping
  Page<PostListItem> listPosts(Pageable pageable) {
    return postService.findPublished(pageable);
  }
}
