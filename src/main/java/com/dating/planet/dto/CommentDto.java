package com.dating.planet.dto;

import java.time.LocalDateTime;

public class CommentDto {
    private Long id;
    private String content;
    private AuthorDto author;
    private LocalDateTime createdAt;

    public CommentDto() {}

    public CommentDto(Long id, String content, AuthorDto author, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.createdAt = createdAt;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public AuthorDto getAuthor() { return author; }
    public void setAuthor(AuthorDto author) { this.author = author; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}






