package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CommentRequest {

    @NotNull(message = "Issue ID must not be null")
    @Pattern(
        regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$",
        message = "Issue ID must be a valid UUID"
    )
    private String issueId;

    @NotBlank(message = "Author must not be empty")
    private String author;

    @NotBlank(message = "Message must not be empty")
    private String message;

    // Constructor
    public CommentRequest(String issueId, String author, String message) {
        this.issueId = issueId;
        this.author = author;
        this.message = message;
    }

    // Getters
    public String getIssueId() {
        return issueId;
    }

    public String getAuthor() {
        return author;
    }

    public String getMessage() {
        return message;
    }
}
