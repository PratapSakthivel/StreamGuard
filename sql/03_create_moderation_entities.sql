-- ============================================================================
-- Script 03: Moderation Audit and Taxonomy Entities
-- Schema: StreamGuardDB
-- Entities: ModerationAction, BannedTerm
-- ============================================================================

USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- 5. ModerationAction Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ModerationAction (
    ActionID INT AUTO_INCREMENT PRIMARY KEY,
    MessageID BIGINT NOT NULL,
    ActionType VARCHAR(20) NOT NULL,
    Reason VARCHAR(200) NOT NULL,
    ActedAt DATETIME(6) NOT NULL,
    CONSTRAINT fk_mod_message FOREIGN KEY (MessageID) 
        REFERENCES ChatMessage(MessageID) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    CONSTRAINT chk_action_type CHECK (ActionType IN ('AutoHidden', 'Escalated', 'ManualHidden', 'Approved', 'ViewerBanned'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ----------------------------------------------------------------------------
-- 6. BannedTerm Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS BannedTerm (
    TermID INT AUTO_INCREMENT PRIMARY KEY,
    Term VARCHAR(100) NOT NULL,
    Severity VARCHAR(20) NOT NULL,
    CONSTRAINT uq_banned_term UNIQUE (Term),
    CONSTRAINT chk_term_severity CHECK (Severity IN ('LOW', 'MEDIUM', 'HIGH', 'CRITICAL'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
