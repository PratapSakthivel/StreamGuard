package com.hexaware.streamguard.entity;

import java.util.HashMap;
import java.util.Map;

/**
 * Moderation rule that scores a message based on viewer message frequency (spam bursts).
 */
public class RateLimitRule extends ModerationRule {
    private int maxMessagesPerWindow;
    private final Map<Integer, Integer> viewerMessageCounts;

    public RateLimitRule() {
        super("RateLimitRule");
        this.maxMessagesPerWindow = 5;
        this.viewerMessageCounts = new HashMap<>();
    }

    public RateLimitRule(String ruleName, int maxMessagesPerWindow) {
        super(ruleName);
        setMaxMessagesPerWindow(maxMessagesPerWindow);
        this.viewerMessageCounts = new HashMap<>();
    }

    public int getMaxMessagesPerWindow() {
        return maxMessagesPerWindow;
    }

    public void setMaxMessagesPerWindow(int maxMessagesPerWindow) {
        if (maxMessagesPerWindow <= 0) {
            throw new IllegalArgumentException("Max messages per window must be positive.");
        }
        this.maxMessagesPerWindow = maxMessagesPerWindow;
    }

    public void resetWindow() {
        viewerMessageCounts.clear();
    }

    @Override
    public int scoreMessage(ChatMessage message) {
        if (message == null) {
            return 0;
        }
        int count = viewerMessageCounts.merge(message.getViewerId(), 1, Integer::sum);
        if (count > maxMessagesPerWindow) {
            int excess = count - maxMessagesPerWindow;
            return Math.min(100, 40 + (excess * 20));
        }
        return 0;
    }
}
