package com.hexaware.streamguard.entity;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Represents a chat message posted by a Viewer in a live Stream.
 */
public class ChatMessage {
    private static final Set<String> VALID_STATUSES = Set.of("Visible", "Hidden", "Escalated", "Flagged");

    private long messageId;
    private int streamId;
    private int viewerId;
    private String content;
    private LocalDateTime postedAt;
    private String status;

    public ChatMessage() {
        this.status = "Visible";
    }

    public ChatMessage(long messageId, int streamId, int viewerId, String content, LocalDateTime postedAt, String status) {
        setMessageId(messageId);
        setStreamId(streamId);
        setViewerId(viewerId);
        setContent(content);
        setPostedAt(postedAt);
        setStatus(status);
    }

    public long getMessageId() {
        return messageId;
    }

    public void setMessageId(long messageId) {
        if (messageId < 0) {
            throw new IllegalArgumentException("Message ID cannot be negative.");
        }
        this.messageId = messageId;
    }

    public int getStreamId() {
        return streamId;
    }

    public void setStreamId(int streamId) {
        if (streamId <= 0) {
            throw new IllegalArgumentException("Stream ID must be positive.");
        }
        this.streamId = streamId;
    }

    public int getViewerId() {
        return viewerId;
    }

    public void setViewerId(int viewerId) {
        if (viewerId <= 0) {
            throw new IllegalArgumentException("Viewer ID must be positive.");
        }
        this.viewerId = viewerId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Chat message content cannot be null or empty.");
        }
        if (content.length() > 500) {
            throw new IllegalArgumentException("Chat message content cannot exceed 500 characters.");
        }
        this.content = content;
    }

    public LocalDateTime getPostedAt() {
        return postedAt;
    }

    public void setPostedAt(LocalDateTime postedAt) {
        if (postedAt == null) {
            throw new IllegalArgumentException("PostedAt timestamp cannot be null.");
        }
        this.postedAt = postedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        String normalized = (status == null || status.trim().isEmpty()) ? "Visible" : status.trim();
        if (!VALID_STATUSES.contains(normalized)) {
            throw new IllegalArgumentException("Invalid chat message status: " + status + ". Allowed: " + VALID_STATUSES);
        }
        this.status = normalized;
    }

    @Override
    public String toString() {
        return "ChatMessage{" +
                "messageId=" + messageId +
                ", streamId=" + streamId +
                ", viewerId=" + viewerId +
                ", content='" + content + '\'' +
                ", postedAt=" + postedAt +
                ", status='" + status + '\'' +
                '}';
    }
}
