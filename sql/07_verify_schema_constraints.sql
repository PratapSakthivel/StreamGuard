-- ============================================================================
-- Script 07: Schema Integrity Verification and Constraint Testing
-- Task S1-T5: Verify primary key, unique, check, default and foreign key constraints
-- ============================================================================

USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- Test 1: Streamer Email Uniqueness & Check Constraint
-- ----------------------------------------------------------------------------
-- [VALID]: Insert new valid streamer
INSERT INTO Streamer (ChannelName, Email) 
VALUES ('ValidStreamer', 'valid_test@novalive.tv');

-- [EXPECTED FAILURE - Duplicate Email (Unique Constraint)]:
-- INSERT INTO Streamer (ChannelName, Email) VALUES ('DuplicateChannel', 'valid_test@novalive.tv');
-- ERROR 1062 (23000): Duplicate entry 'valid_test@novalive.tv' for key 'uq_streamer_email'

-- [EXPECTED FAILURE - Invalid Email Format (Check Constraint)]:
-- INSERT INTO Streamer (ChannelName, Email) VALUES ('BadEmailChannel', 'invalid-email-string');
-- ERROR 3819 (HY000): Check constraint 'chk_streamer_email_format' is violated.

-- Clean up valid test row
DELETE FROM Streamer WHERE Email = 'valid_test@novalive.tv';


-- ----------------------------------------------------------------------------
-- Test 2: Viewer Username Uniqueness & Check Constraint
-- ----------------------------------------------------------------------------
-- [VALID]: Insert new valid viewer
INSERT INTO Viewer (Username, Email) 
VALUES ('ValidViewerTest', 'valid_viewer@domain.com');

-- [EXPECTED FAILURE - Duplicate Username (Unique Constraint)]:
-- INSERT INTO Viewer (Username, Email) VALUES ('ValidViewerTest', 'another_email@domain.com');
-- ERROR 1062 (23000): Duplicate entry 'ValidViewerTest' for key 'uq_viewer_username'

-- Clean up valid test row
DELETE FROM Viewer WHERE Username = 'ValidViewerTest';


-- ----------------------------------------------------------------------------
-- Test 3: Foreign Key Integrity (Stream -> Streamer)
-- ----------------------------------------------------------------------------
-- [VALID]: Insert stream referencing existing streamer (StreamerID: 1)
INSERT INTO Stream (StreamerID, Title, StartedAt, Status) 
VALUES (1, 'Test Stream Validity', NOW(), 'Live');

-- [EXPECTED FAILURE - Non-Existent StreamerID (Foreign Key Constraint)]:
-- INSERT INTO Stream (StreamerID, Title, StartedAt, Status) 
-- VALUES (99999, 'Invalid Stream Ref', NOW(), 'Live');
-- ERROR 1452 (23000): Cannot add or update a child row: a foreign key constraint fails (`StreamGuardDB`.`Stream`, CONSTRAINT `fk_stream_streamer` FOREIGN KEY (`StreamerID`) REFERENCES `Streamer` (`StreamerID`))

-- Clean up valid test stream
DELETE FROM Stream WHERE Title = 'Test Stream Validity';


-- ----------------------------------------------------------------------------
-- Test 4: Check Constraint Validation (Stream Status)
-- ----------------------------------------------------------------------------
-- [EXPECTED FAILURE - Invalid Status Check Constraint]:
-- INSERT INTO Stream (StreamerID, Title, StartedAt, Status) 
-- VALUES (1, 'Invalid Status Stream', NOW(), 'UnknownStatus');
-- ERROR 3819 (HY000): Check constraint 'chk_stream_status' is violated.


-- ----------------------------------------------------------------------------
-- Test 5: Foreign Key Integrity (ChatMessage -> Stream, Viewer)
-- ----------------------------------------------------------------------------
-- [EXPECTED FAILURE - Chat message with invalid StreamID]:
-- INSERT INTO ChatMessage (StreamID, ViewerID, Content, PostedAt, Status) 
-- VALUES (99999, 1, 'Ghost stream test', NOW(6), 'Visible');
-- ERROR 1452 (23000): a foreign key constraint fails (`StreamGuardDB`.`ChatMessage`, CONSTRAINT `fk_chat_stream` ...)

-- [EXPECTED FAILURE - Chat message with invalid ViewerID]:
-- INSERT INTO ChatMessage (StreamID, ViewerID, Content, PostedAt, Status) 
-- VALUES (1, 99999, 'Ghost viewer test', NOW(6), 'Visible');
-- ERROR 1452 (23000): a foreign key constraint fails (`StreamGuardDB`.`ChatMessage`, CONSTRAINT `fk_chat_viewer` ...)


-- ----------------------------------------------------------------------------
-- Test 6: BannedTerm Severity Check Constraint
-- ----------------------------------------------------------------------------
-- [VALID]: Insert new valid banned term
INSERT INTO BannedTerm (Term, Severity) 
VALUES ('temporary_test_banned_term', 'HIGH');

-- [EXPECTED FAILURE - Invalid Severity]:
-- INSERT INTO BannedTerm (Term, Severity) VALUES ('bad_severity_term', 'EXTREME');
-- ERROR 3819 (HY000): Check constraint 'chk_term_severity' is violated.

-- Clean up test banned term
DELETE FROM BannedTerm WHERE Term = 'temporary_test_banned_term';
