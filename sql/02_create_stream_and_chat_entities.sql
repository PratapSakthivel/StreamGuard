-- ============================================================================
-- Script 02: Stream and Chat Activity Entities
-- Schema: StreamGuardDB
-- Entities: Stream, ChatMessage
-- ============================================================================

USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- 3. Stream Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Stream (
    StreamID INT AUTO_INCREMENT PRIMARY KEY,
    StreamerID INT NOT NULL,
    Title VARCHAR(150) NOT NULL,
    StartedAt DATETIME NOT NULL,
    EndedAt DATETIME NULL,
    Status VARCHAR(20) NOT NULL DEFAULT 'Live',
    CONSTRAINT fk_stream_streamer FOREIGN KEY (StreamerID) 
        REFERENCES Streamer(StreamerID) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    CONSTRAINT chk_stream_status CHECK (Status IN ('Live', 'Ended', 'Suspended')),
    CONSTRAINT chk_stream_dates CHECK (EndedAt IS NULL OR EndedAt >= StartedAt)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ----------------------------------------------------------------------------
-- 4. ChatMessage Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ChatMessage (
    MessageID BIGINT AUTO_INCREMENT PRIMARY KEY,
    StreamID INT NOT NULL,
    ViewerID INT NOT NULL,
    Content VARCHAR(500) NOT NULL,
    PostedAt DATETIME(6) NOT NULL,
    Status VARCHAR(20) NOT NULL DEFAULT 'Visible',
    CONSTRAINT fk_chat_stream FOREIGN KEY (StreamID) 
        REFERENCES Stream(StreamID) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    CONSTRAINT fk_chat_viewer FOREIGN KEY (ViewerID) 
        REFERENCES Viewer(ViewerID) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    CONSTRAINT chk_chat_status CHECK (Status IN ('Visible', 'Hidden', 'Escalated', 'Flagged')),
    INDEX idx_stream_posted_at (StreamID, PostedAt)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
