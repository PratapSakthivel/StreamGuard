package com.hexaware.streamguard.entity;

/**
 * Abstract base class for chat moderation scoring rules.
 * Subclasses implement different scoring strategies evaluated polymorphically.
 */
public abstract class ModerationRule {
    private String ruleName;

    public ModerationRule() {
    }

    public ModerationRule(String ruleName) {
        setRuleName(ruleName);
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        if (ruleName == null || ruleName.trim().isEmpty()) {
            throw new IllegalArgumentException("Rule name cannot be null or empty.");
        }
        this.ruleName = ruleName.trim();
    }

    /**
     * Scores a chat message for potential policy violations (0 = clean, 100+ = severe).
     *
     * @param message the ChatMessage to evaluate
     * @return integer risk score
     */
    public abstract int scoreMessage(ChatMessage message);
}
