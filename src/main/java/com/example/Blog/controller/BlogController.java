package com.example.Blog.controller;

import com.example.Blog.entity.Blog;
import com.example.Blog.entity.Comments;
import com.example.Blog.repository.BlogRepository;
import com.example.Blog.service.BlogService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/blog")
public class BlogController {

    private static final Logger log = LoggerFactory.getLogger(BlogController.class);

    private BlogService blogService;

    @Autowired
    public BlogController(BlogService blogService){
        this.blogService=blogService;
    }

    @PostMapping
    public ResponseEntity<Blog> createPost(@RequestBody Blog blog){
           return blogService.createPost(blog);
    }

    @GetMapping
    public ResponseEntity<List<Blog>> getPosts(){
        return blogService.getPosts();
    }

    @PutMapping("/{Id}")
    public ResponseEntity<?> updatePost(@RequestBody Blog blog, @PathVariable Long Id){
        return blogService.updatePost(blog, Id);
    }

    @GetMapping("/{Id}")
    public Blog findObjectById(@PathVariable Long Id){
        Blog obj = blogService.findObjectById(Id);
        return obj;
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<String> deletePost(@PathVariable Long Id){
        return blogService.deletePost(Id);
    }

    @PatchMapping("/{Id}")
    public ResponseEntity<Blog> patchUpdatePost(@PathVariable Long Id, @RequestBody Blog blogBody){
        return blogService.patchUpdatePost(Id, blogBody);
    }


}
