-- ============================================================================
-- Script 01: Database Initialization and User Entities
-- Schema: StreamGuardDB
-- Entities: Streamer, Viewer
-- ============================================================================

CREATE DATABASE IF NOT EXISTS StreamGuardDB;
USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- 1. Streamer Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Streamer (
    StreamerID INT AUTO_INCREMENT PRIMARY KEY,
    ChannelName VARCHAR(100) NOT NULL,
    Email VARCHAR(100) NOT NULL,
    CONSTRAINT uq_streamer_email UNIQUE (Email),
    CONSTRAINT chk_streamer_email_format CHECK (Email LIKE '%_@__%.__%')
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ----------------------------------------------------------------------------
-- 2. Viewer Table
-- ----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Viewer (
    ViewerID INT AUTO_INCREMENT PRIMARY KEY,
    Username VARCHAR(50) NOT NULL,
    Email VARCHAR(100) NOT NULL,
    CONSTRAINT uq_viewer_username UNIQUE (Username),
    CONSTRAINT chk_viewer_email_format CHECK (Email LIKE '%_@__%.__%')
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
