package com.hexaware.streamguard.entity;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Represents a live broadcast session hosted by a Streamer.
 */
public class Stream {
    private static final Set<String> VALID_STATUSES = Set.of("Live", "Ended", "Suspended");

    private int streamId;
    private int streamerId;
    private String title;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private String status;

    public Stream() {
        this.status = "Live";
    }

    public Stream(int streamId, int streamerId, String title, LocalDateTime startedAt, LocalDateTime endedAt, String status) {
        setStreamId(streamId);
        setStreamerId(streamerId);
        setTitle(title);
        setStartedAt(startedAt);
        setEndedAt(endedAt);
        setStatus(status);
    }

    public int getStreamId() {
        return streamId;
    }

    public void setStreamId(int streamId) {
        if (streamId < 0) {
            throw new IllegalArgumentException("Stream ID cannot be negative.");
        }
        this.streamId = streamId;
    }

    public int getStreamerId() {
        return streamerId;
    }

    public void setStreamerId(int streamerId) {
        if (streamerId <= 0) {
            throw new IllegalArgumentException("Streamer ID must be positive.");
        }
        this.streamerId = streamerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Stream title cannot be null or empty.");
        }
        if (title.length() > 150) {
            throw new IllegalArgumentException("Stream title cannot exceed 150 characters.");
        }
        this.title = title.trim();
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        if (startedAt == null) {
            throw new IllegalArgumentException("StartedAt timestamp cannot be null.");
        }
        this.startedAt = startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        if (endedAt != null && this.startedAt != null && endedAt.isBefore(this.startedAt)) {
            throw new IllegalArgumentException("EndedAt cannot be earlier than StartedAt.");
        }
        this.endedAt = endedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        String normalized = (status == null || status.trim().isEmpty()) ? "Live" : status.trim();
        if (!VALID_STATUSES.contains(normalized)) {
            throw new IllegalArgumentException("Invalid stream status: " + status + ". Allowed: " + VALID_STATUSES);
        }
        this.status = normalized;
    }

    @Override
    public String toString() {
        return "Stream{" +
                "streamId=" + streamId +
                ", streamerId=" + streamerId +
                ", title='" + title + '\'' +
                ", startedAt=" + startedAt +
                ", endedAt=" + endedAt +
                ", status='" + status + '\'' +
                '}';
    }
}
