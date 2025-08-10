package com.spring.securitytest.ControllerTest;

import com.spring.securitytest.controller.PostController;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class PostControllerTest {
    private final PostController controller = new PostController();
    @Test
    void getAllPosts_returnsPosts() {
        List<String> posts = controller.getAllPosts();
        assertNotNull(posts);
        assertTrue(posts.size() >= 1);
    }
    @Test
    void createPost_returnsCreatedMessage() {
        String out = controller.createPost("Hello Blog");
        assertEquals("Post created: Hello Blog", out);
    }
}

