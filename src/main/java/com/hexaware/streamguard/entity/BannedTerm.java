package com.hexaware.streamguard.entity;

import java.util.Set;

/**
 * Represents a prohibited keyword or phrase with an associated severity level.
 */
public class BannedTerm {
    private static final Set<String> VALID_SEVERITIES = Set.of("LOW", "MEDIUM", "HIGH", "CRITICAL");

    private int termId;
    private String term;
    private String severity;

    public BannedTerm() {
    }

    public BannedTerm(int termId, String term, String severity) {
        setTermId(termId);
        setTerm(term);
        setSeverity(severity);
    }

    public int getTermId() {
        return termId;
    }

    public void setTermId(int termId) {
        if (termId < 0) {
            throw new IllegalArgumentException("Term ID cannot be negative.");
        }
        this.termId = termId;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        if (term == null || term.trim().isEmpty()) {
            throw new IllegalArgumentException("Banned term cannot be null or empty.");
        }
        if (term.length() > 100) {
            throw new IllegalArgumentException("Banned term cannot exceed 100 characters.");
        }
        this.term = term.trim().toLowerCase();
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        if (severity == null || !VALID_SEVERITIES.contains(severity.trim().toUpperCase())) {
            throw new IllegalArgumentException("Invalid severity: " + severity + ". Allowed: " + VALID_SEVERITIES);
        }
        this.severity = severity.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return "BannedTerm{" +
                "termId=" + termId +
                ", term='" + term + '\'' +
                ", severity='" + severity + '\'' +
                '}';
    }
}
