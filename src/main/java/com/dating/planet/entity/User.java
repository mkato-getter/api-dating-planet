package com.dating.planet.entity;

import java.time.LocalDateTime;

public class User {
	private Long id;
	private String name;
	private String email;
	private String avatar;
	private LocalDateTime createdAt;

	// コンストラクタ
	public User() {}

	public User(String name, String email) {
		this.name = name;
		this.email = email;
		this.createdAt = LocalDateTime.now();
	}

	// getters and setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public LocalDateTime getCreatedAt() { return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

	public String getAvatar() { return avatar; }
	public void setAvatar(String avatar) { this.avatar = avatar; }
}
