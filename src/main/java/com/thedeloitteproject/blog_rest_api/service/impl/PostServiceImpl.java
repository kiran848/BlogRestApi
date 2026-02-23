package com.thedeloitteproject.blog_rest_api.service.impl;


import com.thedeloitteproject.blog_rest_api.entity.Post;
import com.thedeloitteproject.blog_rest_api.exception.ResourceNotFoundException;
import com.thedeloitteproject.blog_rest_api.repository.PostRepository;
import com.thedeloitteproject.blog_rest_api.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllPosts(){
        return postRepository.findAllPostsWithComments();
    }

    @Override
    public Post getPostById(Long id){
      return postRepository.findPostWithComments(id).orElseThrow(() ->
              new ResourceNotFoundException("Post","postId",id));


    }
    @Override
    public Post createPost(Post post){
        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Long id,Post postUpdate){
        //fetch post by id
        Post post =postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","postId",id));
        //set updated value
        post.setTitle(postUpdate.getTitle());
        post.setDescription(postUpdate.getDescription());
        post.setContent(postUpdate.getContent());
        //save updated
        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id){
        Post post =postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","postId",id));
    postRepository.delete(post);
    }
}
