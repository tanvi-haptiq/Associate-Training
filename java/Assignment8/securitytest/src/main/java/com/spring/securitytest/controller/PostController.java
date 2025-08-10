package com.spring.securitytest.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;
//PostController
@RestController
@RequestMapping("/posts")
public class PostController {
    @GetMapping
    public List<String> getAllPosts() {
        return List.of("Post 1", "Post 2");
    }
    @PostMapping
    public String createPost(@RequestBody String post) {
        return "Post created: " + post;
    }
    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable String id) {
        return "Deleted post: " + id;
    }
}