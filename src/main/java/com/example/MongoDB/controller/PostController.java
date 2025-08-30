package com.example.MongoDB.controller;

import com.example.MongoDB.dto.PostCreateDto;
import com.example.MongoDB.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping(path = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<com.example.MongoDB.entity.Post> createPost(
            @ModelAttribute PostCreateDto dto) throws IOException
    {
       com.example.MongoDB.entity.Post post = postService.createPost(dto);

       return ResponseEntity.ok(post);
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<com.example.MongoDB.entity.Post> getPostById(@RequestParam String id) {
        com.example.MongoDB.entity.Post post = postService.getPostById(id);

        return ResponseEntity.ok(post);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<com.example.MongoDB.entity.Post>> getAllPosts() {
        List<com.example.MongoDB.entity.Post> posts = postService.getAllPosts();

        return ResponseEntity.ok(posts);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deletePostById(@RequestParam String id) {
        postService.deletePostById(id);

        return ResponseEntity.ok("The post was successfully deleted");
    }

}
