package com.example.demo.service;

import com.example.demo.model.Comment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final Map<String, List<Comment>> commentStore = new ConcurrentHashMap<>();

    public Comment addComment(Comment comment) {
        commentStore.computeIfAbsent(comment.getIssueId(), k -> new ArrayList<>()).add(comment);
        return comment;
    }

    public List<Comment> getCommentsByIssueId(String issueId) {
        return commentStore.getOrDefault(issueId, List.of());
    }

    public List<Comment> getCommentsByAuthor(String author) {
        return commentStore.values().stream()
                .flatMap(List::stream)
                .filter(c -> c.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }
}
