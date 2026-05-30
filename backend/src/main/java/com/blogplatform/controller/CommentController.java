package com.blogplatform.controller;

import com.blogplatform.dto.ApiResponse;
import com.blogplatform.dto.CommentDTO;
import com.blogplatform.dto.CreateCommentRequest;
import com.blogplatform.entity.Comment;
import com.blogplatform.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiResponse> createComment(
        @PathVariable Long postId,
        @RequestHeader("User-Id") Long userId,
        @RequestBody CreateCommentRequest request) {
        try {
            if (request.getContent() == null || request.getContent().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Comment content is required"));
            }

            Comment comment = commentService.createComment(postId, userId, request);
            CommentDTO commentDTO = commentService.convertToDTO(comment);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Comment created successfully", commentDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiResponse> getCommentsByPostId(@PathVariable Long postId) {
        try {
            List<Comment> comments = commentService.getCommentsByPostId(postId);
            List<CommentDTO> commentDTOs = commentService.convertToDTOList(comments);
            return ResponseEntity.ok(new ApiResponse(true, "Comments retrieved successfully", commentDTOs));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<ApiResponse> deleteComment(
        @PathVariable Long commentId,
        @RequestHeader("User-Id") Long userId) {
        try {
            commentService.deleteComment(commentId, userId);
            return ResponseEntity.ok(new ApiResponse(true, "Comment deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
