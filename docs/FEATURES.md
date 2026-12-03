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
- **Behavior:** Top-left tail on the first incoming bubble in a consecutive sender group; following same-sender bubbles use a fully rounded no-tail shape. Native Compose text, adaptive timestamp placement, responsive width and Light/Dark defaults.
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
  - `app/src/main/kotlin/com/teddy/ui/design/OutgoingMessageBubble.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/ChatMessageScreenPrototype.kt`
- **Behavior:** Shows the selected chat header, doodle wallpaper, privacy notice, date separator, incoming/outgoing sample messages, and message composer.
- **Isolation:** Local sample content and local UI state only. No Supabase, repository, authentication, Realtime, persistence, or real message sending.
- **Acceptance criteria:**
  1. App launches directly into the complete chat-message screen prototype.
  2. Header, message area, wallpaper and composer render together.
  3. Header menu and composer controls provide prototype-only feedback.
  4. Incoming and outgoing bubbles show tails only at the start of consecutive sender groups.
  5. Tail-less bubbles align to the message body edge of the group's first tail-bearing bubble.
  6. Existing adaptive timestamp behavior remains available.
  7. CodeAssist Build, Live Preview and interaction review are required before marking Verified.
- **Verification:** Source committed; user Pull, Build and Live Preview review pending.
- **Next action:** Pull in CodeAssist, Build, then review the complete chat screen and refine UI/UX here before production integration.

### FEAT-006 — Consecutive Message Group Tail Grouping
- **Status:** Implemented-Unverified
- **Source files:** `IncomingMessageBubble.kt`, `OutgoingMessageBubble.kt`, `ChatMessageArea.kt`
- **Behavior:** The first message in each consecutive sender group shows its directional tail. Following messages from the same sender omit the tail and use a standard rounded shape. A sender change starts a new group and restores the tail. Tail-less incoming bubbles shift right by the tail width; tail-less outgoing bubbles shift left by the same width, aligning both to the first bubble's body edge. Group-start spacing is larger than within-group spacing.
- **Verification:** Code committed; CodeAssist Pull, Build and Live Preview review pending.

## Workflow

1. Prototype and refine UI/UX in Teddy-UI with mock data only.
2. User reviews and approves the visual and interaction behavior.
3. Adapt the accepted components into Teddy-WebApp's architecture and real state/data flow.
4. Integrate backend behavior only after the production UI integration is accepted.
5. Build and regression-test Teddy-WebApp separately.

Build success alone does not mean visual acceptance or runtime correctness.


### FEAT-007 — WhatsApp-style Chat List & Tick State Lab
- **Status:** Implemented-Unverified
- **Source files:**
  - `app/src/main/kotlin/com/teddy/ui/design/ChatListPrototype.kt`
  - `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt` (prototype launch host)
- **Behavior:** Sample WhatsApp-style chat list with interactive row tick-state cycling, direct Pending/Sent/Delivered/Read/Unread controls, 1-digit and 2-digit unread badge cases, search, bottom-tab switching, Light/Dark theme and Layout Bounds inspection.
- **Reference geometry:** 48dp avatar; 16×15 tick viewport with exact single/double/pending vector paths; read-blue chat-list tick; green unread timestamp; 20dp minimum circular badge that widens for multiple digits; no “You:” prefix in outgoing preview.
- **Isolation:** Local mock data and Compose state only; no production backend, auth, Realtime, persistence or real receipt mutation.
- **Acceptance criteria:**
  1. Any row tap cycles through Sent → Delivered → Read → Unread and updates its visible tick/time/badge state.
  2. Direct controls can show Pending, Sent, Delivered, Read, Unread 1 and Unread 12 on the first row.
  3. A one-digit unread badge is a centered 20dp circle; multi-digit counts widen into a pill without losing vertical centering.
  4. Search filters chat names and previews.
  5. Light/Dark toggle changes the list palette and tick neutral color.
  6. Bounds toggle outlines avatar, tick and timestamp regions.
  7. Avatar remains 48dp; preview does not prepend “You:”.
  8. CodeAssist Build, Live Preview and interaction review are completed before marking Verified.
- **Verification:** Pull/Build/Preview/device review pending user confirmation.
- **Next action:** Pull CHG-009, Build, then test all interactive states in Live Preview/device before production port.
