-- ============================================================================
-- Script 05: Seed Data for Streams and Banned Terms
-- Schema: StreamGuardDB
-- Target Tables: Stream (15 streams), BannedTerm (16 taxonomy rules)
-- ============================================================================

USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- Populate BannedTerm Table (16 Terms across varying severities)
-- ----------------------------------------------------------------------------
INSERT INTO BannedTerm (TermID, Term, Severity) VALUES
(1, 'hate_speech_slur1', 'CRITICAL'),
(2, 'hate_speech_slur2', 'CRITICAL'),
(3, 'doxxing_address', 'CRITICAL'),
(4, 'death_threat', 'CRITICAL'),
(5, 'buy_followers_now', 'HIGH'),
(6, 'free_crypto_airdrop', 'HIGH'),
(7, 'click_this_suspicious_link', 'HIGH'),
(8, 'toxic_abusive_insult', 'HIGH'),
(9, 'idiot_noob', 'MEDIUM'),
(10, 'trash_player', 'MEDIUM'),
(11, 'sell_gold_cheap', 'MEDIUM'),
(12, 'follow_4_follow', 'MEDIUM'),
(13, 'sub2sub', 'LOW'),
(14, 'caps_lock_screaming', 'LOW'),
(15, 'discord_gg_promo', 'LOW'),
(16, 'telegram_crypto_pump', 'HIGH');

-- ----------------------------------------------------------------------------
-- Populate Stream Table (15 Streams across Live and Ended states)
-- ----------------------------------------------------------------------------
INSERT INTO Stream (StreamID, StreamerID, Title, StartedAt, EndedAt, Status) VALUES
(1, 1, 'Cyberpunk 2077 Night City Exploration - Hard Mode', '2026-11-15 18:00:00', NULL, 'Live'),
(2, 2, 'Valorant Radiant Ranked Climb with Squad', '2026-11-15 19:30:00', NULL, 'Live'),
(3, 3, 'Indie Game Showcase: Hollow Knight Silksong Speculation', '2026-11-15 14:00:00', '2026-11-15 17:45:00', 'Ended'),
(4, 4, 'Apex Legends Season 28 Masters Push', '2026-11-15 20:00:00', NULL, 'Live'),
(5, 5, 'Chill Cozy Minecraft Mega Build Stream', '2026-11-15 16:00:00', NULL, 'Live'),
(6, 6, 'Gran Turismo 7 24h Nürburgring Challenge', '2026-11-15 12:00:00', '2026-11-15 16:30:00', 'Ended'),
(7, 7, 'Next-Gen GPU Benchmarks & Live Tech Q&A', '2026-11-15 17:00:00', '2026-11-15 20:15:00', 'Ended'),
(8, 8, 'Elden Ring Shadow of the Erdtree No-Hit Run', '2026-11-15 21:00:00', NULL, 'Live'),
(9, 9, 'Call of Duty Warzone Resurgence Trios', '2026-11-15 18:45:00', NULL, 'Live'),
(10, 10, 'World of Warcraft Mythic+ Dungeon Push', '2026-11-15 15:30:00', '2026-11-15 19:00:00', 'Ended'),
(11, 11, 'Counter-Strike 2 Premier League Matches', '2026-11-15 21:30:00', NULL, 'Live'),
(12, 12, 'Overwatch 2 Competitive Grandmaster Lobby', '2026-11-15 19:00:00', NULL, 'Live'),
(13, 1, 'Late Night Chill & Community Just Chatting', '2026-11-14 22:00:00', '2026-11-15 02:00:00', 'Ended'),
(14, 2, 'Subscriber Custom Matches & Giveaways', '2026-11-14 18:00:00', '2026-11-14 21:30:00', 'Ended'),
(15, 4, 'Morning Aim Routine & Warmup', '2026-11-15 08:00:00', '2026-11-15 10:30:00', 'Ended');
