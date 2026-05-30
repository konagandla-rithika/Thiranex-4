package com.blogplatform.service;

import com.blogplatform.dto.CommentDTO;
import com.blogplatform.dto.CreateCommentRequest;
import com.blogplatform.entity.BlogPost;
import com.blogplatform.entity.Comment;
import com.blogplatform.entity.User;
import com.blogplatform.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserService userService;
    private final BlogPostService blogPostService;

    public CommentService(CommentRepository commentRepository, UserService userService, BlogPostService blogPostService) {
        this.commentRepository = commentRepository;
        this.userService = userService;
        this.blogPostService = blogPostService;
    }

    public Comment createComment(Long postId, Long userId, CreateCommentRequest request) throws Exception {
        Optional<BlogPost> postOptional = blogPostService.getPostById(postId);
        if (postOptional.isEmpty()) {
            throw new Exception("Blog post not found");
        }

        Optional<User> userOptional = userService.getUserById(userId);
        if (userOptional.isEmpty()) {
            throw new Exception("User not found");
        }

        Comment comment = new Comment(request.getContent(), userOptional.get(), postOptional.get());
        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByBlogPostIdOrderByCreatedAtDesc(postId);
    }

    public void deleteComment(Long commentId, Long userId) throws Exception {
        Optional<Comment> commentOptional = commentRepository.findById(commentId);

        if (commentOptional.isEmpty()) {
            throw new Exception("Comment not found");
        }

        Comment comment = commentOptional.get();
        if (!comment.getUser().getId().equals(userId)) {
            throw new Exception("Unauthorized: You can only delete your own comments");
        }

        commentRepository.deleteById(commentId);
    }

    public CommentDTO convertToDTO(Comment comment) {
        return new CommentDTO(
            comment.getId(),
            comment.getContent(),
            comment.getCreatedAt(),
            userService.convertToDTO(comment.getUser()),
            comment.getBlogPost().getId()
        );
    }

    public List<CommentDTO> convertToDTOList(List<Comment> comments) {
        return comments.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
