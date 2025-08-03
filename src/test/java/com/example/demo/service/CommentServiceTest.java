package com.example.demo.service;

import com.example.demo.model.Comment;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CommentServiceTest {

    private final CommentService service = new CommentService();

    @Test
    void testAddAndGetCommentsByIssueId() {
        Comment c = new Comment("issue-123e4567-e89b-12d3-a456-426614174000", "john", "Looks good");
        service.addComment(c);
        List<Comment> comments = service.getCommentsByIssueId(c.getIssueId());
        assertEquals(1, comments.size());
        assertEquals("john", comments.get(0).getAuthor());
    }

    @Test
    void testGetCommentsByAuthor() {
        service.addComment(new Comment("issue1", "alice", "first"));
        service.addComment(new Comment("issue2", "alice", "second"));
        List<Comment> comments = service.getCommentsByAuthor("alice");
        assertEquals(2, comments.size());
    }
}
