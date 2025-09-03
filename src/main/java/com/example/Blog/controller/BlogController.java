package com.example.Blog.controller;

import com.example.Blog.entity.Blog;
import com.example.Blog.entity.Comments;
import com.example.Blog.repository.BlogRepository;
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

    @Autowired
    BlogRepository blogRepository;

    @PostMapping
    public ResponseEntity<Blog> createPost(@RequestBody Blog blog){
        try {
            for (Comments comment : blog.getCommentsList()) {
                comment.setBlog(blog);
            }
            Blog response = blogRepository.save(blog);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }

    }

    @GetMapping
    public ResponseEntity<List<Blog>> getPosts(){
        try {
            List<Blog> allBlogs = blogRepository.findAll();
            return new ResponseEntity<>(allBlogs, HttpStatus.OK);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(null, HttpStatus.CONFLICT);
    }


    @PutMapping("/{Id}")
    public ResponseEntity<?> updatePost(@RequestBody Blog blog, @PathVariable Long Id){
        try {
            Blog obj = findObjectById(Id);
            obj.setPost(blog.getPost());
            obj.setTitle(blog.getTitle());
            obj.setAuthor_name(blog.getAuthor_name());
            obj.setPublished_date(blog.getPublished_date());
            Blog updatedBlog = blogRepository.save(obj);
            return new ResponseEntity<>(updatedBlog, HttpStatus.OK);
        }catch (Exception e){
            log.info("Something is wrong: {} ", e.getMessage());
            return new ResponseEntity<>("Error: blog has not updated " + e.getMessage(), HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/{Id}")
    public Blog findObjectById(@PathVariable Long Id){
        try{
            return blogRepository.findById(Long.valueOf(Id)).
                    orElseThrow(() -> new RuntimeException("Blog not found with id " + Id));

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<String> deletePost(@PathVariable Long Id){
        try{
            Blog obj = findObjectById(Id);
            blogRepository.delete(obj);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Blog Deleted", HttpStatus.GONE);
    }

    @PatchMapping("/{Id}")
    public ResponseEntity<Blog> patchUpdatePost(@PathVariable Long Id, @RequestBody Blog blogBody){
        try {
            Blog updateObj = findObjectById(Id);

            if (blogBody.getPost() != null) {
                updateObj.setPost(blogBody.getPost());
            }
            if (blogBody.getTitle() != null) {
                updateObj.setTitle(blogBody.getTitle());
            }
            if (blogBody.getAuthor_name() != null) {
                updateObj.setAuthor_name(blogBody.getAuthor_name());
            }
            if (blogBody.getPublished_date() != null) {
                updateObj.setPublished_date(blogBody.getPublished_date());
            }

            Blog update = blogRepository.save(updateObj);
            return new ResponseEntity<>(update, HttpStatus.ACCEPTED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }




}
