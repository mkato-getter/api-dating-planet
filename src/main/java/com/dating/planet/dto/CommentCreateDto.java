package com.dating.planet.dto;

public class CommentCreateDto {
    private String content;

    public CommentCreateDto() {}

    public CommentCreateDto(String content) {
        this.content = content;
    }

    // getters and setters
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}






