package com.hexaware.streamguard.entity;

/**
 * Represents a viewer participating in live-stream chats.
 */
public class Viewer {
    private int viewerId;
    private String username;
    private String email;

    public Viewer() {
    }

    public Viewer(int viewerId, String username, String email) {
        this.viewerId = viewerId;
        setUsername(username);
        setEmail(email);
    }

    public int getViewerId() {
        return viewerId;
    }

    public void setViewerId(int viewerId) {
        if (viewerId < 0) {
            throw new IllegalArgumentException("Viewer ID cannot be negative.");
        }
        this.viewerId = viewerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty.");
        }
        if (username.length() > 50) {
            throw new IllegalArgumentException("Username cannot exceed 50 characters.");
        }
        this.username = username.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid viewer email format: " + email);
        }
        if (email.length() > 100) {
            throw new IllegalArgumentException("Email cannot exceed 100 characters.");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return "Viewer{" +
                "viewerId=" + viewerId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
