# Teddy-UI — Changelog

প্রতিটি meaningful app code change chronological order-এ থাকবে। এটি Git history-এর বিকল্প নয়; প্রতিটি entry-তে actual code commit SHA থাকবে। Documentation/process change আলাদা section-এ থাকবে।

## Entry format

- Change ID
- Date; Type: Feature / Fix / Refactor / UI / Performance / Security / Build
- Summary and reason
- Previous behavior → new behavior
- Changed files
- Implementation notes
- Related Feature/Bug/Decision IDs
- Code commit SHA/message
- Documentation sync commit SHA
- Build / Preview / Device / Tests (separate)
- Status and follow-up

## Historical baseline

### CHG-000 — Initial Android app source baseline
- **Date:** 2026-12-01 (commit timestamp)
- **Type:** Initial project baseline
- **Summary:** Android app starter source repository-তে যোগ হয়েছে।
- **Observed behavior:** MainActivity-তে Greeting("World") call; Greeting composable text দেখায়; Preview functions আছে।
- **Changed source:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt সহ initial Android project files।
- **Code commit:** 48c71c35a5ff38c593061709101327be9b51d93c — First Commit
- **Verification:** CodeAssist Build / Preview / Device — Not confirmed.
- **Status:** Baseline only; first confirmed feature change pending.

## App code changes

### CHG-001 — Single-file WhatsApp-inspired Incoming Message Bubble
- **Date:** 2026-12-01
- **Type:** UI / Feature
- **Summary:** Starter Greeting UI-কে একটি Incoming Message Bubble demo দিয়ে প্রতিস্থাপন করা হয়েছে। User requirement অনুযায়ী Bubble Tail top-left-এ এবং সব implementation একটিমাত্র Kotlin source file-এ রাখা হয়েছে।
- **Previous behavior → new behavior:** `Greeting("World")` text → customizable incoming bubble demo with message, timestamp, curved top-left tail, Light/Dark colors and Compose Previews.
- **Changed source:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt` (only app source file changed).
- **Implementation:** Native Compose `Box`/`Text`; one custom `Shape`/`Path` defines the continuous rounded body + top-left tail. No Canvas-based text drawing and no new dependency.
- **Customization:** message, timestamp, colors, max width, corner radius, tail width/height and horizontal/vertical padding.
- **Related Feature/Decision:** FEAT-003; ADR-005.
- **Code commits:** `5e16e9cdcad8d7578496e1a9f2bd4e524bd99dfa` — Add single-file incoming message bubble with top-left tail; `be947f518d15e02dcff574755f77ee623f421ae1` — Fix Compose system theme import.
- **Documentation sync commit SHA:** ebf1d31829bf3d223995dde32e2479b188e3ee85 — DOC-005 Record CHG-001 incoming bubble implementation.
- **Build / Preview / Device / Tests:** Not run / not user-confirmed.
- **Status:** Implemented-Unverified; Pull and CodeAssist Build pending.

## Documentation / workflow history

### DOC-001 — Initial documentation set
- **Date:** 2026-12-01
- **Files:** docs/README.md, docs/Build-History-01.md, docs/MASTER_DOCUMENTATION.md
- **Commits:** 6ad0e74bc6f93513a65bf4139de6282793419f54, 07d1d6966fb27cb47f0b36a1968845daf3b97705, b4a0d1805c5928b588aca7224220d8382754f855
- **Summary:** Initial progress tracker, handover rules and build log.

### DOC-002 — Documentation system expansion
- **Date:** 2026-12-01
- **Summary:** Master dashboard, change/feature/bug/decision tracking, architecture, testing, release records and Pull → Build/Preview workflow introduced. Build History moved under docs/build-history/.
- **Commit SHA:** 6980261f0e984e5e8aa74b1214ff5a3eae4b4fac — Expand project documentation and change tracking system.
- **Verification:** GitHub docs/tree verification; app Build Not Applicable.
