package com.example.Blog.service;

import com.example.Blog.controller.BlogController;
import com.example.Blog.entity.Blog;
import com.example.Blog.entity.Comments;
import com.example.Blog.repository.BlogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    private static final Logger log = LoggerFactory.getLogger(BlogController.class);

    @Autowired
    BlogRepository blogRepository;

    public ResponseEntity<Blog> createPost(Blog blog) {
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

    public ResponseEntity<List<Blog>> getPosts() {
        try {
            List<Blog> allBlogs = blogRepository.findAll();
            return new ResponseEntity<>(allBlogs, HttpStatus.OK);
        }catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
    }

    public ResponseEntity<?> updatePost(Blog blog, Long id) {
        try {
            Blog obj = findObjectById(id);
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

    public Blog findObjectById(Long Id) {
        try{
            return blogRepository.findById(Long.valueOf(Id)).
                    orElseThrow(() -> new RuntimeException("Blog not found with id " + Id));
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public ResponseEntity<String> deletePost(Long id) {
        try{
            Blog obj = findObjectById(id);
            blogRepository.delete(obj);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Blog Deleted", HttpStatus.GONE);
    }

    public ResponseEntity<Blog> patchUpdatePost(Long id, Blog blogBody) {
        try {
            Blog updateObj = findObjectById(id);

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
