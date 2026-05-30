package com.blogplatform.service;

import com.blogplatform.dto.BlogPostDTO;
import com.blogplatform.dto.CreateBlogPostRequest;
import com.blogplatform.entity.BlogPost;
import com.blogplatform.entity.User;
import com.blogplatform.repository.BlogPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BlogPostService {
    private final BlogPostRepository blogPostRepository;
    private final UserService userService;

    public BlogPostService(BlogPostRepository blogPostRepository, UserService userService) {
        this.blogPostRepository = blogPostRepository;
        this.userService = userService;
    }

    public BlogPost createPost(Long userId, CreateBlogPostRequest request) throws Exception {
        Optional<User> userOptional = userService.getUserById(userId);
        if (userOptional.isEmpty()) {
            throw new Exception("User not found");
        }

        BlogPost post = new BlogPost(request.getTitle(), request.getContent(), userOptional.get());
        return blogPostRepository.save(post);
    }

    public List<BlogPost> getAllPosts() {
        return blogPostRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<BlogPost> getPostById(Long id) {
        return blogPostRepository.findById(id);
    }

    public List<BlogPost> getUserPosts(Long userId) {
        return blogPostRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public BlogPost updatePost(Long postId, Long userId, CreateBlogPostRequest request) throws Exception {
        Optional<BlogPost> postOptional = blogPostRepository.findById(postId);

        if (postOptional.isEmpty()) {
            throw new Exception("Post not found");
        }

        BlogPost post = postOptional.get();
        if (!post.getUser().getId().equals(userId)) {
            throw new Exception("Unauthorized: You can only edit your own posts");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        return blogPostRepository.save(post);
    }

    public void deletePost(Long postId, Long userId) throws Exception {
        Optional<BlogPost> postOptional = blogPostRepository.findById(postId);

        if (postOptional.isEmpty()) {
            throw new Exception("Post not found");
        }

        BlogPost post = postOptional.get();
        if (!post.getUser().getId().equals(userId)) {
            throw new Exception("Unauthorized: You can only delete your own posts");
        }

        blogPostRepository.deleteById(postId);
    }

    public BlogPostDTO convertToDTO(BlogPost post) {
        return new BlogPostDTO(
            post.getId(),
            post.getTitle(),
            post.getContent(),
            post.getCreatedAt(),
            post.getUpdatedAt(),
            userService.convertToDTO(post.getUser())
        );
    }

    public List<BlogPostDTO> convertToDTOList(List<BlogPost> posts) {
        return posts.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
