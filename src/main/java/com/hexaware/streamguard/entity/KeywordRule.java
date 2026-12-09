package com.hexaware.streamguard.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Moderation rule that scores a message based on occurrences of banned terms.
 */
public class KeywordRule extends ModerationRule {
    private static final Map<String, Integer> SEVERITY_SCORES = Map.of(
            "LOW", 20,
            "MEDIUM", 45,
            "HIGH", 80,
            "CRITICAL", 100
    );

    private List<BannedTerm> bannedTerms;

    public KeywordRule() {
        super("KeywordRule");
        this.bannedTerms = new ArrayList<>();
    }

    public KeywordRule(String ruleName, List<BannedTerm> bannedTerms) {
        super(ruleName);
        setBannedTerms(bannedTerms);
    }

    public List<BannedTerm> getBannedTerms() {
        return bannedTerms;
    }

    public void setBannedTerms(List<BannedTerm> bannedTerms) {
        if (bannedTerms == null) {
            throw new IllegalArgumentException("Banned terms list cannot be null.");
        }
        this.bannedTerms = new ArrayList<>(bannedTerms);
    }

    @Override
    public int scoreMessage(ChatMessage message) {
        if (message == null || message.getContent() == null) {
            return 0;
        }
        String lowerContent = message.getContent().toLowerCase();
        int totalScore = 0;
        for (BannedTerm term : bannedTerms) {
            if (lowerContent.contains(term.getTerm())) {
                totalScore += SEVERITY_SCORES.getOrDefault(term.getSeverity(), 20);
            }
        }
        return totalScore;
    }
}
