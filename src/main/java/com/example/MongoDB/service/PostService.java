package com.example.MongoDB.service;

import com.example.MongoDB.entity.Post;
import com.example.MongoDB.repository.PostRepository;
import com.example.MongoDB.dto.PostCreateDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public Post createPost(PostCreateDto dto) throws IOException {
        Post post = new Post();
        post.setId(dto.getId());
        post.setText(dto.getText());
        post.setImageData(dto.getImageFile().getBytes());

        return postRepository.save(post);
    }

    public Post getPostById(String id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found."));
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public void deletePostById(String id) {
        postRepository.deleteById(id);
    }

}
