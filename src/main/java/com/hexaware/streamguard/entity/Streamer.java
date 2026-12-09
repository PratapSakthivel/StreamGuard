package com.hexaware.streamguard.entity;

/**
 * Represents a live-stream creator on the Nova Live platform.
 */
public class Streamer {
    private int streamerId;
    private String channelName;
    private String email;

    public Streamer() {
    }

    public Streamer(int streamerId, String channelName, String email) {
        this.streamerId = streamerId;
        setChannelName(channelName);
        setEmail(email);
    }

    public int getStreamerId() {
        return streamerId;
    }

    public void setStreamerId(int streamerId) {
        if (streamerId < 0) {
            throw new IllegalArgumentException("Streamer ID cannot be negative.");
        }
        this.streamerId = streamerId;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        if (channelName == null || channelName.trim().isEmpty()) {
            throw new IllegalArgumentException("Channel name cannot be null or empty.");
        }
        if (channelName.length() > 100) {
            throw new IllegalArgumentException("Channel name cannot exceed 100 characters.");
        }
        this.channelName = channelName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid streamer email format: " + email);
        }
        if (email.length() > 100) {
            throw new IllegalArgumentException("Email cannot exceed 100 characters.");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return "Streamer{" +
                "streamerId=" + streamerId +
                ", channelName='" + channelName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
