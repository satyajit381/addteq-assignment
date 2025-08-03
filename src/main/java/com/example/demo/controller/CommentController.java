package com.example.demo.controller;

import com.example.demo.model.Comment;
import com.example.demo.model.CommentRequest; 
import com.example.demo.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@Validated
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(@RequestBody @Valid CommentRequest request) {
        Comment comment = new Comment(request.getIssueId(), request.getAuthor(), request.getMessage());
        return ResponseEntity.ok(commentService.addComment(comment));
    }

    @GetMapping
    public ResponseEntity<List<Comment>> getComments(@RequestParam(required = false) String issueId,
                                                     @RequestParam(required = false) String author) {
        if (issueId != null) {
            return ResponseEntity.ok(commentService.getCommentsByIssueId(issueId));
        } else if (author != null) {
            return ResponseEntity.ok(commentService.getCommentsByAuthor(author));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
