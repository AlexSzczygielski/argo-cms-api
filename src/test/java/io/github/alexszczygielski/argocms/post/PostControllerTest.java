package io.github.alexszczygielski.argocms.post;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PostController.class)
class PostControllerTest {
  @Autowired private MockMvc mockMvc;

  @MockitoBean private PostService postService;

  @Test
  void listPosts_publishedPost_returnsOk() throws Exception {
    PostListItem post =
        new PostListItem(1L, "Some title", "Some summary", Instant.parse("2026-01-01T10:00:00Z"));

    when(postService.findPublished(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(post)));

    mockMvc.perform(get("/api/posts")).andExpect(status().isOk());
  }

  @Test
  void listPosts_publishedPost_returnsPageOfPosts() throws Exception {
    String title = "Some title";
    PostListItem post =
        new PostListItem(1L, title, "Some summary", Instant.parse("2026-01-01T10:00:00Z"));

    when(postService.findPublished(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(post)));

    mockMvc
        .perform(get("/api/posts"))
        .andExpect(jsonPath("$.content[0].title").value(title))
        .andExpect(jsonPath("$.page.totalElements").value(1));
  }

  @Test
  void listPosts_pageAndSizeGiven_passesThemToService() throws Exception {
    int expectedPageNumber = 1;
    int expectedPageSize = 10;
    Pageable expectedPageable = PageRequest.of(expectedPageNumber, expectedPageSize);
    PostListItem post =
        new PostListItem(1L, "Some title", "Some summary", Instant.parse("2026-01-01T10:00:00Z"));

    when(postService.findPublished(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(post)));

    mockMvc.perform(
        get("/api/posts")
            .param("page", String.valueOf(expectedPageNumber))
            .param("size", String.valueOf(expectedPageSize)));
    verify(postService).findPublished(expectedPageable);
  }
}
