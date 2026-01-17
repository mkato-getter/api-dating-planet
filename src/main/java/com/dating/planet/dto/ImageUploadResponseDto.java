package com.dating.planet.dto;

import java.time.LocalDateTime;

public class ImageUploadResponseDto {
    private Long imageId;
    private String url;
    private String key;
    private String imageType;
    private String comment;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ImageUploadResponseDto() {}

    public ImageUploadResponseDto(Long imageId, String url, String key, String imageType, String comment, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.imageId = imageId;
        this.url = url;
        this.key = key;
        this.imageType = imageType;
        this.comment = comment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // getters and setters
    public Long getImageId() { return imageId; }
    public void setImageId(Long imageId) { this.imageId = imageId; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getImageType() { return imageType; }
    public void setImageType(String imageType) { this.imageType = imageType; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}






