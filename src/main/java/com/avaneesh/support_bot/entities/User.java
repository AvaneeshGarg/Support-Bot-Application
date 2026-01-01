package com.avaneesh.support_bot.entities;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {
	@org.springframework.data.annotation.Id
	private String userId;
	
	private String name;
	private String email;
	
	private String role;
	private String status;
	
	private LocalDateTime createdAt;
	private LocalDateTime lastLogin;
	
	private String country;
	private String preferredLanguage;
	public User(String userId, String name, String email, String role, String status, LocalDateTime createdAt,
			LocalDateTime lastLogin, String country, String preferredLanguage) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.role = role;
		this.status = status;
		this.createdAt = createdAt;
		this.lastLogin = lastLogin;
		this.country = country;
		this.preferredLanguage = preferredLanguage;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getLastLogin() {
		return lastLogin;
	}
	public void setLastLogin(LocalDateTime lastLogin) {
		this.lastLogin = lastLogin;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPreferredLanguage() {
		return preferredLanguage;
	}
	public void setPreferredLanguage(String preferredLanguage) {
		this.preferredLanguage = preferredLanguage;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", role=" + role + ", status="
				+ status + ", createdAt=" + createdAt + ", lastLogin=" + lastLogin + ", country=" + country
				+ ", preferredLanguage=" + preferredLanguage + "]";
	}
	
	
}
