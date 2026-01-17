package com.dating.planet.dto;

import java.util.Map;

public class PresignedUrlResponseDto {
    private String presignedUrl;
    private String s3Key;
    private Map<String, String> uploadFields;

    public PresignedUrlResponseDto() {}

    public PresignedUrlResponseDto(String presignedUrl, String s3Key, Map<String, String> uploadFields) {
        this.presignedUrl = presignedUrl;
        this.s3Key = s3Key;
        this.uploadFields = uploadFields;
    }

    // getters and setters
    public String getPresignedUrl() { return presignedUrl; }
    public void setPresignedUrl(String presignedUrl) { this.presignedUrl = presignedUrl; }

    public String getS3Key() { return s3Key; }
    public void setS3Key(String s3Key) { this.s3Key = s3Key; }

    public Map<String, String> getUploadFields() { return uploadFields; }
    public void setUploadFields(Map<String, String> uploadFields) { this.uploadFields = uploadFields; }
}






