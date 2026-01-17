package com.dating.planet.entity;

import java.time.LocalDateTime;

public class DatePlan {
	private Long id;
	private String title;
	private String description;
	private LocalDateTime planDate;
	private String location;
	private String time;
	private String category;
	private String imageUrl;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Long userId;
	private Integer likes;
	private Integer comments;

	// コンストラクタ
	public DatePlan() {}

	public DatePlan(String title, String description, LocalDateTime planDate, String location, Long userId) {
		this.title = title;
		this.description = description;
		this.planDate = planDate;
		this.location = location;
		this.userId = userId;
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
		this.likes = 0;
		this.comments = 0;
	}

	// getters and setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public LocalDateTime getPlanDate() { return planDate; }
	public void setPlanDate(LocalDateTime planDate) { this.planDate = planDate; }

	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }

	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

	public Long getUserId() { return userId; }
	public void setUserId(Long userId) { this.userId = userId; }

	public String getTime() { return time; }
	public void setTime(String time) { this.time = time; }

	public String getCategory() { return category; }
	public void setCategory(String category) { this.category = category; }

	public String getImageUrl() { return imageUrl; }
	public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

	public LocalDateTime getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

	public Integer getLikes() { return likes; }
	public void setLikes(Integer likes) { this.likes = likes; }

	public Integer getComments() { return comments; }
	public void setComments(Integer comments) { this.comments = comments; }
}