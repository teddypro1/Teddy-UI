# Teddy-UI — Feature Registry

প্রতিটি user-facing capability বা বড় technical capability-এর স্থায়ী Feature ID থাকবে। Evidence ছাড়া status উন্নীত করা যাবে না।

## Status definitions

- Planned — scope/idea লেখা, implementation শুরু হয়নি।
- In Progress — implementation চলছে।
- Implemented-Unverified — code আছে, verification নেই।
- Verified — acceptance criteria ও প্রয়োজনীয় verification evidence পূরণ।
- Deprecated — আর ব্যবহার হবে না; replacement উল্লেখ করতে হবে।

## Feature inventory

### FEAT-001 — Starter Greeting Screen
- **Status:** Deprecated
- **Replacement:** FEAT-005 — Chat Message Screen UI/UX Prototype.
- **Notes:** Starter screen আর app launch route নয়।

### FEAT-002 — Centered Click Me Button with Toast
- **Status:** Planned
- **Notes:** বর্তমান chat-screen transfer scope-এর অংশ নয়।

### FEAT-003 — WhatsApp-inspired Incoming Message Bubble
- **Status:** Implemented-Unverified
- **Source:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Behavior:** Top-left tail, rounded body, native Compose message text, adaptive timestamp placement, responsive width and Light/Dark defaults.
- **Verification:** Earlier source history includes user-confirmed builds; current integrated screen Build/Preview verification is pending.

### FEAT-004 — Chat Header Presence Subtitle Prototype
- **Status:** Deprecated
- **Replacement:** `ChatHeader.kt`, ported from the selected Teddy-WebApp header design.
- **Notes:** This earlier experiment is not used by the current app entry screen. Its source is retained for history only.

### FEAT-005 — Chat Message Screen UI/UX Prototype
- **Status:** Implemented-Unverified
- **Purpose:** Transfer the current Teddy-WebApp chat conversation UI into Teddy-UI as an isolated refinement workspace.
- **Source files:**
  - `app/src/main/kotlin/com/teddy/ui/design/ChatHeader.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatWallpaper.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatDateSeparator.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatEncryptionNotice.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatMessageArea.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatMessageScreenPrototype.kt`
- **Behavior:** Shows the selected chat header, doodle wallpaper, privacy notice, date separator, incoming/outgoing sample messages, and message composer.
- **Isolation:** Local sample content and local UI state only. No Supabase, repository, authentication, Realtime, persistence, or real message sending.
- **Acceptance criteria:**
  1. App launches directly into the complete chat-message screen prototype.
  2. Header, message area, wallpaper and composer render together.
  3. Header menu and composer controls provide prototype-only feedback.
  4. Existing incoming bubble tail and adaptive timestamp behavior remain available.
  5. CodeAssist Build, Live Preview and interaction review are required before marking Verified.
- **Verification:** Source committed; user Pull, Build and Live Preview review pending.
- **Next action:** Pull in CodeAssist, Build, then review the complete chat screen and refine UI/UX here before production integration.

## Workflow

1. Prototype and refine UI/UX in Teddy-UI with mock data only.
2. User reviews and approves the visual and interaction behavior.
3. Adapt the accepted components into Teddy-WebApp's architecture and real state/data flow.
4. Integrate backend behavior only after the production UI integration is accepted.
5. Build and regression-test Teddy-WebApp separately.

Build success alone does not mean visual acceptance or runtime correctness.
