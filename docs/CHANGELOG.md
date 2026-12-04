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
- **Changed source (initial version):** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`.
- **Implementation:** Native Compose `Box`/`Text`; one custom `Shape`/`Path` defines the continuous rounded body + top-left tail. No Canvas-based text drawing and no new dependency.
- **Customization:** message, timestamp, colors, max width, corner radius, tail width/height and horizontal/vertical padding.
- **Related Feature/Decision:** FEAT-003; ADR-005.
- **Code commits:** `5e16e9cdcad8d7578496e1a9f2bd4e524bd99dfa` — Add single-file incoming message bubble with top-left tail; `be947f518d15e02dcff574755f77ee623f421ae1` — Fix Compose system theme import.
- **Documentation sync commit SHA:** ebf1d31829bf3d223995dde32e2479b188e3ee85 — DOC-005 Record CHG-001 incoming bubble implementation.
- **Build:** Build #1 successful (user-confirmed) for the CHG-001 source, before CHG-002 correction.
- **Preview / Device / Tests:** Not confirmed.
- **Status:** Initial implementation built; tail visibility defect reported by user and corrected under CHG-002.

### CHG-002 — Move bubble into dedicated file and correct visible top-left tail
- **Date:** 2026-12-01
- **Type:** UI / Fix / Refactor
- **Reason:** User reported that the previous tail was not visible and requested a dedicated `IncomingMessageBubble.kt` so MainActivity stays small.
- **Previous → new:** Bubble implementation and preview were embedded in MainActivity; now MainActivity only hosts the screen and all bubble code is in IncomingMessageBubble.kt. Previous path did not extend beyond the body bounds; new path includes a left-side tail region and draws the tail outward from the body's top-left.
- **Changed files:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`; new `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Native Compose Text/layout; custom Shape/Path only for the combined bubble body and outward top-left tail. Start padding reserves the tail area. No new dependency.
- **Related:** FEAT-003, ADR-005, ADR-006.
- **Code commit:** `24fe10251497082620f37d1192d39c473f7abb0b` — CHG-002 Move incoming bubble to dedicated file and fix top-left tail.
- **Documentation sync:** DOC-008 (Build #2 and CHG-003 update).
- **Build:** Build #2 successful (user-confirmed) for exact tested HEAD `c301888575a136b0a476c7757291ddd4664e4ecc`.
- **Preview / Device:** Not confirmed.
- **Status:** Implemented and Build-tested; visual verification of tail remains user feedback.

### CHG-003 — Straight tail upper edge and bottom-right timestamp
- **Date:** 2026-12-01
- **Type:** UI / Fix
- **Reason:** User confirmed CHG-002 Build success and requested a straight, unbent upper tail edge plus timestamp at the bubble's bottom-right rather than inline after the final message line.
- **Previous → new:** Tail's upper boundary was curved; it is now a straight horizontal edge level with the bubble top. Timestamp was appended to the message's annotated text; it is now a separate native Compose Text aligned to the end beneath the message.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Replaced the tail's upper cubic segment with a straight Path line; changed the inner content to a Column with message Text followed by end-aligned timestamp Text. No new dependency.
- **Related:** FEAT-003, ADR-005.
- **Code commit:** `4e334445bc11a9c4bcf278e27d483ae8d02e1997` and `47459a4961572399572fecbb4cb3b0eccfcf34b5` — CHG-003 Straighten tail top edge and anchor it exactly to the bubble top; place timestamp bottom-right.
- **Build / Preview / Device:** CHG-003 Build pending; Preview and device not confirmed.
- **Status:** Implemented-Unverified; Pull → Build → inspect straight tail edge and bottom-right timestamp.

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


### CHG-004 — Adaptive maximum width for incoming bubble
- **Date:** 2026-12-01
- **Type:** UI / Responsive layout
- **Reason:** A fixed `maxWidth: Dp` does not adapt reliably across phones, split-screen, landscape and larger windows. The width should be derived from the actual space available to the chat content.
- **Previous → new:** Fixed `maxWidth = 520.dp` → maximum width calculated from the parent constraints through `BoxWithConstraints`.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Removed the public fixed `maxWidth` parameter and added adaptive fractions of the available parent width: 0.88 below 600dp, 0.72 below 840dp, 0.60 below 1200dp, and 0.52 at/above 1200dp. `widthIn(max = responsiveMaxWidth)` remains a maximum constraint, so short messages retain their natural width and longer messages wrap at the responsive limit. The measured parent should be the bounded chat-content area, not the physical display width.
- **Rationale note:** These fractions are project design heuristics, not mandatory Android platform percentages. No new dependency.
- **Related:** FEAT-003, ADR-007.
- **Code commit:** `611a52127b1cf731348e1434e558348539383f93` — CHG-004 Add adaptive incoming bubble width.
- **Documentation sync:** DOC-009 (this commit).
- **Build / Preview / Device:** Pending user Pull and Build; Preview/device not confirmed.
- **Status:** Implemented-Unverified; Pull → Build → test across narrow, medium and wide parent widths.


### CHG-005 — Adaptive final-line timestamp placement
- **Date:** 2026-12-01
- **Type:** UI / Text layout refinement
- **Reason:** User's WhatsApp reference shows the timestamp should share the final visual message line only when the complete timestamp fits in its remaining horizontal space. If it does not fit, timestamp moves to a new right-aligned line; message words must keep their independently calculated wrapping.
- **Previous → new:** Separate Column rows always placed timestamp below the message → custom Compose Layout measures message text independently, then positions timestamp beside the final line when possible or below it when not.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Native Compose Text remains responsible for both message and timestamp. The custom Layout reads the message TextLayoutResult final-line geometry, checks the complete timestamp width plus a 4dp gap, and places timestamp at the final line's lower edge or on a separate right-aligned line. No dependency added; existing responsive width, shape, tail and colors retained.
- **Related:** FEAT-003, ADR-008.
- **Code commit:** `cb79ee33c47b3c86418bca1842d0ae4528c9971b` — CHG-005 Add adaptive final-line timestamp layout.
- **Documentation sync:** DOC-010 (this commit).
- **Build / Preview / Device:** Pending user Pull and Build; Preview/device not confirmed.
- **Status:** Implemented-Unverified; Pull → Build → visually inspect both timestamp-fit and timestamp-overflow cases, ensuring message word wrapping is unchanged.


### CHG-006 — Fix timestamp right alignment and layout measurement
- **Date:** 2026-12-01
- **Type:** UI / Bug fix
- **Reason:** Review of the merged CHG-005 source found that timestamp was placed immediately after the final text glyph rather than aligned to the right edge of the bubble content. The state-held TextLayoutResult could also be stale after width changes.
- **Previous → new:** Timestamp x-position used `lastLineRight + gap` and layout state retained a prior TextLayoutResult → SubcomposeLayout obtains the message's current TextLayoutResult during the current measure pass and positions timestamp against the content's right edge.
- **Layout behavior:** A single-line bubble may grow naturally to fit its timestamp beside the message. For multi-line text, timestamp shares the final line only if the complete timestamp plus 4dp gap fits inside the message-established width; otherwise timestamp alone occupies a right-aligned additional line. Message word wrapping is not narrowed to reserve timestamp space. Timestamp line-height is 16sp to match the message line rhythm.
- **Additional correction:** Restored the explicit newline in the demo message changed by the user's `line breaking` commit, preserving a multi-line preview scenario while retaining that commit in history.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Related:** BUG-001, FEAT-003, ADR-008.
- **Code commit:** `508ab9ed4c1ecc2ae4b34ec025b3c21967ff3fa8` — CHG-006 Fix timestamp alignment and measurement.
- **Documentation sync:** DOC-011 (this commit).
- **Build / Preview / Device:** Pending user Pull and Build; no successful verification claimed.
- **Status:** Implemented-Unverified; verify single-line, multi-line-fit, multi-line-overflow and width-change cases.


### FIX-002 — Correct Compose SubcomposeLayout imports
- **Date:** 2026-12-01
- **Related change:** CHG-006
- **Problem:** CodeAssist compiler reported unresolved `SubcomposeLayout` and `roundToPx`. The SubcomposeLayout import incorrectly referenced `androidx.compose.foundation.layout`; the actual API package is `androidx.compose.ui.layout`. `Dp.roundToPx()` is available from the active Density/MeasureScope receiver and does not need a top-level import.
- **Fix:** Changed the SubcomposeLayout import to `androidx.compose.ui.layout.SubcomposeLayout` and removed the invalid `androidx.compose.ui.unit.roundToPx` import. The remaining receiver/type errors were cascading from the unresolved layout API and are expected to resolve with the corrected import.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Code commit:** `3284597833638e723cd260b8877c3dc1283174d6`.
- **Build:** Pending user Pull and Build; no compile success claimed.


### FIX-003 — Clamp custom layout dimensions using Constraints ranges
- **Date:** 2026-12-01
- **Related change:** CHG-006
- **Problem:** CodeAssist reported unresolved `Constraints.constrainWidth()` and `constrainHeight()` calls.
- **Fix:** Replaced both calls with the supported integer range operation: `contentWidth.coerceIn(constraints.minWidth, constraints.maxWidth)` and the equivalent height expression. This clamps the custom Layout's reported dimensions to the incoming minimum and maximum constraints without relying on unavailable helper methods.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Code commit:** `c8c6280423074a732580aca7467f42de303a7dfa`.
- **Build:** Pending user Pull and Build; no compile success claimed.


### CHG-007 — Lower inline timestamp for WhatsApp-like visual baseline
- **Date:** 2026-12-01
- **Type:** UI / Visual refinement
- **Reason:** User's Live Preview screenshot showed that the inline timestamp's bottom alignment made it appear to share exactly the same vertical line position as the final message line. User requested the subtle lower placement seen in WhatsApp while preserving the message line layout.
- **Previous → new:** Inline timestamp was bottom-aligned to the final message line's measured bottom → timestamp is shifted down by 2dp when it fits beside the final line; the additional vertical extent is included in the custom layout height, preserving the outer bottom padding.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Added a placement-only 2dp offset for the inline timestamp. Message Text measurement, line breaking, final-word position, timestamp horizontal alignment, and the separate-line overflow behavior are unchanged. No dependency added.
- **Related:** FEAT-003, ADR-008, ADR-009.
- **Code commit:** `1949fb3e8e1717608595a81ee86369c36f3f5940` — CHG-007 Lower inline timestamp for WhatsApp-like baseline.
- **Build / Preview / Device:** Build #5 passed (user-confirmed 2026-12-03); updated Live Preview/device screenshot after this refinement is still pending.
- **Status:** Build-verified; visual verification pending updated screenshot feedback.

### DOC-014 — Record CHG-007 and Build #4
- **Date:** 2026-12-01
- **Summary:** Recorded the user-confirmed FIX-003 Build #4 and the new CHG-007 inline timestamp visual refinement across the project status and verification records.
- **Code commit:** `1949fb3e8e1717608595a81ee86369c36f3f5940`.
- **Verification:** Documentation-only sync; app Build not applicable.

### DOC-015 — Record user-confirmed CHG-007 Build #5
- **Date:** 2026-12-03
- **Summary:** Recorded successful CodeAssist Build #5 for CHG-007 in Build History, Master and Testing. Live Preview remains unconfirmed.
- **Code commit:** `1949fb3e8e1717608595a81ee86369c36f3f5940`.
- **Verification:** Documentation-only sync; app Build not applicable.


### CHG-008 — Match incoming tail to supplied SVG geometry
- **Date:** 2026-12-03
- **Type:** UI / Shape geometry refinement
- **Reason:** User supplied a Gemini Canvas HTML reference containing the exact incoming-tail SVG path and requested that the Android bubble use that geometry.
- **Previous → new:** The incoming tail used an independently approximated custom curve with 14dp × 17dp defaults and a 16dp body radius → the combined Compose Shape now traces the reference SVG's 8×13 viewBox path and cubic Bézier control points, with defaults of 8dp × 13dp and a 12dp body radius.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Implementation:** Scales the original SVG coordinates to the configurable tail dimensions and joins the tail directly to the rounded body in one Compose Path. The top-left body corner remains square, matching the reference's `border-top-left-radius: 0`. Existing native Text, adaptive width, timestamp SubcomposeLayout, 2dp inline timestamp offset, theme colors and one-file component structure are retained. No dependency added.
- **Reference:** User-uploaded `WhatsApp Tasdit Chat Screen.html`, SVG incoming-tail path (viewBox 0 0 8 13; path beginning `M1.533 2.568L8 11.193V0H2.812...`).
- **Related:** FEAT-003, ADR-005, ADR-010.
- **Code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea` — CHG-008 Match incoming bubble tail to supplied SVG geometry.
- **Build / Preview / Device:** Pending user Pull and Build; visual tail comparison not yet confirmed.
- **Status:** Implemented-Unverified; Pull → Build → compare incoming tail silhouette, attachment and body corner against the supplied reference.



### FIX-004 — Preserve the supplied SVG cubic curve direction
- **Date:** 2026-12-03
- **Related change:** CHG-008
- **Problem:** The SVG tail's curved segment is traversed in reverse while joining it to the body outline; its two Bézier control points must also be reversed to preserve the exact source curve.
- **Fix:** Swapped the two cubic control points in the Compose Path while retaining the same endpoints and SVG geometry.
- **Changed file:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea`.
- **Verification:** Pull → Build → visual comparison pending user confirmation.


## 2026-12-03 — FEAT-004 Chat Header presence prototype
- Added an isolated Chat Header prototype focused only on the missing Online / Last seen subtitle; the existing Teddy-WebApp header was not recreated in production.
- Added switchable Online and Last seen sample states, plus prototype-only feedback for back, call and overflow actions.
- Updated MainActivity to host the new prototype for CodeAssist Live Preview.
- No production repository, backend, Supabase, authentication, presence subscription or call functionality changed.
- CodeAssist Pull/Build/Preview verification pending user confirmation.


### CHG-009 — Interactive WhatsApp-style Chat List & Tick State Lab
- **Date:** 2026-12-03
- **Type:** UI / Interactive prototype
- **Reason:** User reported that the supplied Chat List HTML is interactive and asked for the same kind of interaction in Teddy-UI before any production integration.
- **Previous → new:** MainActivity launched the chat-message screen prototype → MainActivity now launches an isolated Chat List prototype with local state controls.
- **Changed files:** `app/src/main/kotlin/com/teddy/ui/design/ChatListPrototype.kt` (new); `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`.
- **Implementation:** Compose-only sample chat list; row tap cycles Sent → Delivered → Read → Unread; direct controls cover Pending, Sent, Delivered, Read, Unread 1 and Unread 12. Search, bottom-tab selection, Light/Dark toggle and Layout Bounds inspection are interactive. Tick icons use the supplied 16×15 vector paths. Avatar stays 48dp; unread time is green; the 20dp minimum unread badge expands for multi-digit counts; preview has no “You:” prefix. No new dependency.
- **Isolation:** Mock content and Compose state only. No production data, backend, auth, persistence, Realtime or receipt writes.
- **Related Feature:** FEAT-007.
- **Code commits:** `2552ac9526282d75e39691b9d625e5cc641261cd` — add interactive list; `c98932a9af07d824fbad651d7930805261cc2a1a` — launch it from MainActivity.
- **Documentation sync:** DOC-019 (this documentation commit).
- **Build / Preview / Device:** Pending user Pull and Build; Live Preview/device interaction not yet confirmed.
- **Status:** Implemented-Unverified. Pull → Build → inspect the row states, single/multi-digit unread badges, search, theme, bounds and navigation interactions before visual acceptance.

## 2026-12-04 — CHG-011 Keyboard stability and source consolidation
- Removed the overlapping pixel-based viewport shrink compensation from `MessagingLabScreen.kt`; IME resize now uses one conditional bottom re-anchor rather than a second `scrollBy()` adjustment.
- Declared `android:windowSoftInputMode="adjustResize"` for the Activity so the composer can be laid out above the keyboard.
- Consolidated reusable chat UI components into `MessagingLabComponents.kt` and retained standalone experiments in `PrototypeScreens.kt`; the Kotlin source set now has four files: `MainActivity.kt`, `MessagingLabScreen.kt`, `MessagingLabComponents.kt` and `PrototypeScreens.kt`.
- No UI mock interactions or prototype screens were intentionally removed. No Teddy-WebApp production code or backend was changed.
- Source-level verification only; Android Build and keyboard/device behavior remain pending user confirmation.

## 2026-12-04 — CHG-012 Focused Chat UX and prototype cleanup
- Refined Chat List search feedback, clear-button touch target, new-chat accessibility label, and accurate in-memory mock footer.
- Refined Chat Screen system Back navigation, scroll coordination across message updates and IME changes, bottom detection, composer sizing/touch targets/accessibility, and explicit feedback for UI-only actions.
- Removed the standalone `PrototypeScreens.kt` file and the isolated incoming-bubble demo/preview; retained reusable components required by the integrated Chat List and Chat Screen.
- Teddy-WebApp production source and backend were not changed. Android Build/device UX verification pending user confirmation.
