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
