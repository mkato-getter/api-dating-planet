package com.dating.planet.dto;

public class ImageUploadCompleteDto {
    private String s3Key;
    private String fileName;
    private Long fileSize;
    private String contentType;
    private String imageType;
    private String comment;

    public ImageUploadCompleteDto() {}

    public ImageUploadCompleteDto(String s3Key, String fileName, Long fileSize, String contentType, String imageType, String comment) {
        this.s3Key = s3Key;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.contentType = contentType;
        this.imageType = imageType;
        this.comment = comment;
    }

    // getters and setters
    public String getS3Key() { return s3Key; }
    public void setS3Key(String s3Key) { this.s3Key = s3Key; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getImageType() { return imageType; }
    public void setImageType(String imageType) { this.imageType = imageType; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}






