package com.hexaware.streamguard.main;

import com.hexaware.streamguard.entity.BannedTerm;
import com.hexaware.streamguard.entity.ChatMessage;
import com.hexaware.streamguard.entity.KeywordRule;
import com.hexaware.streamguard.entity.ModerationAction;
import com.hexaware.streamguard.entity.ModerationRule;
import com.hexaware.streamguard.entity.RateLimitRule;
import com.hexaware.streamguard.entity.Stream;
import com.hexaware.streamguard.entity.Streamer;
import com.hexaware.streamguard.entity.Viewer;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Sprint 2 Console Demo: demonstrates OOP entity encapsulation, validation,
 * and polymorphic ModerationRule scoring without database connectivity.
 */
public class DomainModelDemo {
    public static void main(String[] args) {
        System.out.println("=== StreamGuard Sprint 2: Domain Model & Polymorphism Demo ===");

        Streamer streamer = new Streamer(1, "CyberNinja_Live", "cyberninja@novalive.tv");
        Viewer cleanViewer = new Viewer(1, "NovaWatcher01", "novawatcher01@gmail.com");
        Viewer spamViewer = new Viewer(5, "SpamBot_Alpha", "spambot_alpha@fakeinbox.com");
        Stream stream = new Stream(1, streamer.getStreamerId(), "Cyberpunk 2077 Night City Run",
                LocalDateTime.now().minusMinutes(30), null, "Live");

        System.out.println("\n[1] Created Domain Entities:");
        System.out.println("  " + streamer);
        System.out.println("  " + stream);
        System.out.println("  " + cleanViewer);
        System.out.println("  " + spamViewer);

        // Polymorphic rule list
        List<BannedTerm> bannedTerms = List.of(
                new BannedTerm(1, "free_crypto_airdrop", "HIGH"),
                new BannedTerm(2, "idiot_noob", "MEDIUM"),
                new BannedTerm(3, "doxxing_address", "CRITICAL")
        );

        List<ModerationRule> rules = List.of(
                new KeywordRule("BannedKeywordFilter", bannedTerms),
                new RateLimitRule("BurstSpamDetector", 2)
        );

        List<ChatMessage> incomingMessages = List.of(
                new ChatMessage(101L, stream.getStreamId(), cleanViewer.getViewerId(),
                        "GG well played!", LocalDateTime.now(), "Visible"),
                new ChatMessage(102L, stream.getStreamId(), spamViewer.getViewerId(),
                        "Click here for free_crypto_airdrop now!", LocalDateTime.now(), "Visible"),
                new ChatMessage(103L, stream.getStreamId(), spamViewer.getViewerId(),
                        "You are an idiot_noob", LocalDateTime.now(), "Visible"),
                new ChatMessage(104L, stream.getStreamId(), spamViewer.getViewerId(),
                        "Spam burst message #3", LocalDateTime.now(), "Visible")
        );

        System.out.println("\n[2] Polymorphic Scoring Across Mixed ModerationRule List:");
        for (ChatMessage msg : incomingMessages) {
            int totalScore = 0;
            for (ModerationRule rule : rules) {
                int score = rule.scoreMessage(msg);
                totalScore += score;
            }
            String decision = totalScore >= 80 ? "AutoHidden" : (totalScore >= 40 ? "Escalated" : "Visible");
            System.out.printf("  Msg #%d (Viewer %d): \"%s\" -> Total Score: %d -> Decision: %s%n",
                    msg.getMessageId(), msg.getViewerId(), msg.getContent(), totalScore, decision);

            if (!"Visible".equals(decision)) {
                msg.setStatus(decision.equals("AutoHidden") ? "Hidden" : "Escalated");
                ModerationAction action = new ModerationAction(1, msg.getMessageId(), decision,
                        "Rule score threshold exceeded (" + totalScore + ")", LocalDateTime.now());
                System.out.println("    -> Logged: " + action);
            }
        }

        System.out.println("\n[3] Encapsulation & Validation Rule Violations:");
        try {
            new Streamer(2, "BadEmailStreamer", "not-an-email");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught expected Streamer validation error: " + e.getMessage());
        }

        try {
            new Stream(2, 1, "Invalid Status Stream", LocalDateTime.now(), null, "UnknownStatus");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught expected Stream validation error: " + e.getMessage());
        }

        System.out.println("\n=== Demo Complete ===");
    }
}
