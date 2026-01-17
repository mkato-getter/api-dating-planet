package com.dating.planet.dto;

public class PresignedUrlRequestDto {
    private String fileName;
    private Long fileSize;
    private String contentType;
    private String imageType;

    public PresignedUrlRequestDto() {}

    public PresignedUrlRequestDto(String fileName, Long fileSize, String contentType, String imageType) {
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.contentType = contentType;
        this.imageType = imageType;
    }

    // getters and setters
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getImageType() { return imageType; }
    public void setImageType(String imageType) { this.imageType = imageType; }
}






