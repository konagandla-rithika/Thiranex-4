package com.blogplatform.controller;

import com.blogplatform.dto.ApiResponse;
import com.blogplatform.dto.BlogPostDTO;
import com.blogplatform.dto.CreateBlogPostRequest;
import com.blogplatform.entity.BlogPost;
import com.blogplatform.service.BlogPostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "http://localhost:3000")
public class BlogPostController {
    private final BlogPostService blogPostService;

    public BlogPostController(BlogPostService blogPostService) {
        this.blogPostService = blogPostService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createPost(
        @RequestHeader("User-Id") Long userId,
        @RequestBody CreateBlogPostRequest request) {
        try {
            if (request.getTitle() == null || request.getTitle().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Title is required"));
            }
            if (request.getContent() == null || request.getContent().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Content is required"));
            }

            BlogPost post = blogPostService.createPost(userId, request);
            BlogPostDTO postDTO = blogPostService.convertToDTO(post);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Post created successfully", postDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllPosts() {
        try {
            List<BlogPost> posts = blogPostService.getAllPosts();
            List<BlogPostDTO> postDTOs = blogPostService.convertToDTOList(posts);
            return ResponseEntity.ok(new ApiResponse(true, "Posts retrieved successfully", postDTOs));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getPostById(@PathVariable Long id) {
        try {
            Optional<BlogPost> postOptional = blogPostService.getPostById(id);
            if (postOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            BlogPostDTO postDTO = blogPostService.convertToDTO(postOptional.get());
            return ResponseEntity.ok(new ApiResponse(true, "Post retrieved successfully", postDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> getUserPosts(@PathVariable Long userId) {
        try {
            List<BlogPost> posts = blogPostService.getUserPosts(userId);
            List<BlogPostDTO> postDTOs = blogPostService.convertToDTOList(posts);
            return ResponseEntity.ok(new ApiResponse(true, "User posts retrieved successfully", postDTOs));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updatePost(
        @PathVariable Long id,
        @RequestHeader("User-Id") Long userId,
        @RequestBody CreateBlogPostRequest request) {
        try {
            if (request.getTitle() == null || request.getTitle().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Title is required"));
            }
            if (request.getContent() == null || request.getContent().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Content is required"));
            }

            BlogPost post = blogPostService.updatePost(id, userId, request);
            BlogPostDTO postDTO = blogPostService.convertToDTO(post);
            return ResponseEntity.ok(new ApiResponse(true, "Post updated successfully", postDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletePost(
        @PathVariable Long id,
        @RequestHeader("User-Id") Long userId) {
        try {
            blogPostService.deletePost(id, userId);
            return ResponseEntity.ok(new ApiResponse(true, "Post deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
