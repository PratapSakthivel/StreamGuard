# StreamGuard Database Schema and Entity-Relationship Specification

## 1. Overview
StreamGuardDB is a normalized relational database designed to back the **StreamGuard** real-time moderation platform for **Nova Live**. The database models streamers, viewers, streams, continuous incoming chat messages, moderation audit trails, and banned keyword taxonomies.

---

## 2. Entity-Relationship Diagram (Mermaid)

```mermaid
erDiagram
    STREAMER ||--o{ STREAM : "hosts"
    STREAM ||--o{ CHAT_MESSAGE : "contains"
    VIEWER ||--o{ CHAT_MESSAGE : "posts"
    CHAT_MESSAGE ||--o{ MODERATION_ACTION : "triggers"
    BANNED_TERM {
        int TermID PK
        varchar(100) Term
        varchar(20) Severity
    }

    STREAMER {
        int StreamerID PK
        varchar(100) ChannelName
        varchar(100) Email UK
    }

    VIEWER {
        int ViewerID PK
        varchar(50) Username UK
        varchar(100) Email
    }

    STREAM {
        int StreamID PK
        int StreamerID FK
        varchar(150) Title
        datetime StartedAt
        datetime EndedAt
        varchar(20) Status
    }

    CHAT_MESSAGE {
        bigint MessageID PK
        int StreamID FK
        int ViewerID FK
        varchar(500) Content
        datetime(6) PostedAt
        varchar(20) Status
    }

    MODERATION_ACTION {
        int ActionID PK
        bigint MessageID FK
        varchar(20) ActionType
        varchar(200) Reason
        datetime(6) ActedAt
    }
```

---

## 3. Relationships Mapping
1. **Streamer to Stream (1 : N)**: One streamer hosts many streams. `Stream.StreamerID` references `Streamer.StreamerID`.
2. **Stream to ChatMessage (1 : N)**: One stream contains many chat messages. `ChatMessage.StreamID` references `Stream.StreamID`.
3. **Viewer to ChatMessage (1 : N)**: One viewer authors many chat messages. `ChatMessage.ViewerID` references `Viewer.ViewerID`.
4. **ChatMessage to ModerationAction (1 : N)**: One chat message can have multiple moderation audit actions. `ModerationAction.MessageID` references `ChatMessage.MessageID`.
5. **BannedTerm (Reference Table)**: Standalone taxonomy defining banned keywords and severity levels (`LOW`, `MEDIUM`, `HIGH`, `CRITICAL`).

---

## 4. Performance Indexes
- **ChatMessage compound index `idx_chat_stream_posted` on `(StreamID, PostedAt)`**: Optimizes low-latency chat timeline queries and real-time sliding moderation windows.
