# StreamGuard: Relational Database Schema Documentation

## Database Information
- **Database Name**: `StreamGuardDB`
- **RDBMS Engine**: MySQL 8.x (InnoDB Engine, utf8mb4 charset)
- **Target Platform**: Nova Live Real-Time Chat Moderation Platform

---

## DDL Scripts Execution Order
To deploy the database, execute the scripts sequentially:

| Order | Script File | Description |
|:---|:---|:---|
| 1 | [sql/01_create_user_entities.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/01_create_user_entities.sql) | Creates database and `Streamer`, `Viewer` tables with email uniqueness and format checks. |
| 2 | [sql/02_create_stream_and_chat_entities.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/02_create_stream_and_chat_entities.sql) | Creates `Stream` and `ChatMessage` tables with foreign keys and compound index `(StreamID, PostedAt)`. |
| 3 | [sql/03_create_moderation_entities.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/03_create_moderation_entities.sql) | Creates `ModerationAction` audit log and `BannedTerm` dictionary with severity constraints. |
| 4 | [sql/04_seed_streamers_and_viewers.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/04_seed_streamers_and_viewers.sql) | Populates 12 streamers and 20 baseline viewers. |
| 5 | [sql/05_seed_streams_and_banned_terms.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/05_seed_streams_and_banned_terms.sql) | Populates 15 active/past streams and 16 banned term classifications. |
| 6 | [sql/06_seed_chat_and_moderation_records.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/06_seed_chat_and_moderation_records.sql) | Populates 220 chat messages (high volume) and 44 moderation audit actions. |
| 7 | [sql/07_verify_schema_constraints.sql](file:///c:/Users/ELCOT/Desktop/HEXAWARE%20INCREMENTAL%20CAPSTONE%20PROJECT/sql/07_verify_schema_constraints.sql) | Schema integrity tests asserting unique, foreign key, and domain check constraints. |

---

## Verification & Integrity Assurance
All tables and constraints have been designed to adhere to:
- 3rd Normal Form (3NF).
- Referential integrity with cascading updates and deletes.
- Index optimization on `(StreamID, PostedAt)` to ensure sub-second moderation sliding-window query speeds.
