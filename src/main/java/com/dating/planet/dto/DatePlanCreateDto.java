package com.dating.planet.dto;

public class DatePlanCreateDto {
    private String title;
    private String description;
    private String location;
    private String date;
    private String time;
    private String category;
    private String imageUrl;

    public DatePlanCreateDto() {}

    public DatePlanCreateDto(String title, String description, String location, String date, String time, String category, String imageUrl) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
        this.category = category;
        this.imageUrl = imageUrl;
    }

    // getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}






