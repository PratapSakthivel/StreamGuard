package com.hexaware.streamguard.entity;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Represents an automated or manual moderation action taken on a ChatMessage.
 */
public class ModerationAction {
    private static final Set<String> VALID_ACTION_TYPES = Set.of(
            "AutoHidden", "Escalated", "ManualHidden", "Approved", "ViewerBanned"
    );

    private int actionId;
    private long messageId;
    private String actionType;
    private String reason;
    private LocalDateTime actedAt;

    public ModerationAction() {
    }

    public ModerationAction(int actionId, long messageId, String actionType, String reason, LocalDateTime actedAt) {
        setActionId(actionId);
        setMessageId(messageId);
        setActionType(actionType);
        setReason(reason);
        setActedAt(actedAt);
    }

    public int getActionId() {
        return actionId;
    }

    public void setActionId(int actionId) {
        if (actionId < 0) {
            throw new IllegalArgumentException("Action ID cannot be negative.");
        }
        this.actionId = actionId;
    }

    public long getMessageId() {
        return messageId;
    }

    public void setMessageId(long messageId) {
        if (messageId <= 0) {
            throw new IllegalArgumentException("Message ID must be positive.");
        }
        this.messageId = messageId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        if (actionType == null || !VALID_ACTION_TYPES.contains(actionType.trim())) {
            throw new IllegalArgumentException("Invalid action type: " + actionType + ". Allowed: " + VALID_ACTION_TYPES);
        }
        this.actionType = actionType.trim();
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Moderation reason cannot be null or empty.");
        }
        if (reason.length() > 200) {
            throw new IllegalArgumentException("Moderation reason cannot exceed 200 characters.");
        }
        this.reason = reason.trim();
    }

    public LocalDateTime getActedAt() {
        return actedAt;
    }

    public void setActedAt(LocalDateTime actedAt) {
        if (actedAt == null) {
            throw new IllegalArgumentException("ActedAt timestamp cannot be null.");
        }
        this.actedAt = actedAt;
    }

    @Override
    public String toString() {
        return "ModerationAction{" +
                "actionId=" + actionId +
                ", messageId=" + messageId +
                ", actionType='" + actionType + '\'' +
                ", reason='" + reason + '\'' +
                ", actedAt=" + actedAt +
                '}';
    }
}
