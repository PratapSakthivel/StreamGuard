-- ============================================================================
-- Script 04: Seed Data for Streamers and Viewers
-- Schema: StreamGuardDB
-- Target Tables: Streamer, Viewer (12+ sample records each)
-- ============================================================================

USE StreamGuardDB;

-- ----------------------------------------------------------------------------
-- Populate Streamer Table (12 Streamers)
-- ----------------------------------------------------------------------------
INSERT INTO Streamer (StreamerID, ChannelName, Email) VALUES
(1, 'CyberNinja_Live', 'cyberninja@novalive.tv'),
(2, 'ValkyriePlays', 'valkyrie@novalive.tv'),
(3, 'PixelPioneer', 'pixel@novalive.tv'),
(4, 'ShadowStrikeFPS', 'shadowstrike@novalive.tv'),
(5, 'AuraGaming', 'aura@novalive.tv'),
(6, 'RetroRacer', 'retroracer@novalive.tv'),
(7, 'TechTitanReview', 'techtitan@novalive.tv'),
(8, 'CosmicQuest', 'cosmicquest@novalive.tv'),
(9, 'ApexPredator99', 'apexpredator@novalive.tv'),
(10, 'MysticMage', 'mysticmage@novalive.tv'),
(11, 'FrostByteGaming', 'frostbyte@novalive.tv'),
(12, 'SolarPulse', 'solarpulse@novalive.tv');

-- ----------------------------------------------------------------------------
-- Populate Viewer Table (20 Viewers)
-- ----------------------------------------------------------------------------
INSERT INTO Viewer (ViewerID, Username, Email) VALUES
(1, 'NovaWatcher01', 'novawatcher01@gmail.com'),
(2, 'GamerGuy_X', 'gamerguy_x@yahoo.com'),
(3, 'SpeedyGonzales', 'speedy@outlook.com'),
(4, 'TrollMaster99', 'trollmaster99@protonmail.com'),
(5, 'SpamBot_Alpha', 'spambot_alpha@fakeinbox.com'),
(6, 'HyperActiveCat', 'hypercat@gmail.com'),
(7, 'BluePhoenix', 'bluephoenix@gmail.com'),
(8, 'DarkKnight2026', 'darkknight@outlook.com'),
(9, 'ToxicAvenger', 'toxic_avenger@mail.com'),
(10, 'FriendlyGamer', 'friendly@gmail.com'),
(11, 'ChillVibesOnly', 'chillvibes@gmail.com'),
(12, 'LunaStarlight', 'luna.star@yahoo.com'),
(13, 'RageQuitter99', 'ragequitter@protonmail.com'),
(14, 'CodeNinja', 'codeninja@dev.io'),
(15, 'EchoChamber', 'echo@echo.org'),
(16, 'SilentBob', 'silentbob@silent.com'),
(17, 'SpamCannon', 'spamcannon@botnet.net'),
(18, 'GlitchHunter', 'glitch@tester.io'),
(19, 'ViperBite', 'viper@toxic.com'),
(20, 'AcePilot', 'acepilot@aero.com');
