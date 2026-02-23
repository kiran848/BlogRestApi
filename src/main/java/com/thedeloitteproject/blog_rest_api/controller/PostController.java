package com.thedeloitteproject.blog_rest_api.controller;

import com.thedeloitteproject.blog_rest_api.entity.Post;
import com.thedeloitteproject.blog_rest_api.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/posts")
@RestController
public class PostController {

    @Autowired
    private PostService postService;


    @GetMapping
    public ResponseEntity<List<Post>> getAllPost(){
        List<Post> posts= postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
     public ResponseEntity<Post> getPostById(@PathVariable Long id){
        Post posts = postService.getPostById(id);
        return ResponseEntity.ok(posts);
    }
    //create posts
    @PostMapping
    public ResponseEntity<Post> createPost(@Valid @RequestBody Post post) {
        Post createdPost=postService.createPost(post);
        return new ResponseEntity<>(createdPost,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody Post post){
        Post updatedPost=postService.updatePost(id, post);
        return ResponseEntity.ok(post);

    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id){
        postService.deletePost(id);
    }

}
