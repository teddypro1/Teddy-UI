# Teddy-UI — Decision Log

স্থায়ী প্রভাব ফেলে এমন product/technical decision এখানে থাকবে। পুরোনো rationale জানা না থাকলে “not recorded” লিখুন; পরে বানিয়ে rationale যোগ করবেন না।

## Existing project constraints (observed; historical rationale not recorded)

### ADR-001 — Kotlin as app language
- **Status:** Accepted / existing baseline
- **Decision:** Android app source Kotlin-এ।
- **Evidence:** Current MainActivity ও module configuration.
- **Rationale:** Historical rationale not recorded.

### ADR-002 — Jetpack Compose for UI
- **Status:** Accepted / existing baseline
- **Decision:** UI Jetpack Compose-এ।
- **Evidence:** MainActivity uses setContent and composables.
- **Rationale:** Historical rationale not recorded.

### ADR-003 — Material 3 UI components
- **Status:** Accepted / existing baseline
- **Decision:** Material 3 project UI stack-এর অংশ।
- **Evidence:** Existing source/project setup.
- **Rationale:** Historical rationale not recorded.

### ADR-004 — Main working branch is main
- **Status:** Accepted / workflow constraint
- **Decision:** User permission ছাড়া কাজ main branch-এ হবে।
- **Evidence:** Established project workflow.
- **Rationale:** Single-branch CodeAssist/GitHub workflow maintain করা।

### ADR-005 — Native Compose bubble with a custom top-left tail
- **Date:** 2026-12-01
- **Status:** Accepted
- **Context/problem:** User wants a WhatsApp-inspired Incoming Message Bubble, including the top-left tail, with all implementation kept in one editable Kotlin file.
- **Decision:** Use native Jetpack Compose layout and Text components. Define the bubble silhouette (rounded body + curved top-left tail) with one custom `Shape` backed by `Path`. Initially all code was placed in MainActivity.kt; later user requested a dedicated component file, recorded in ADR-006.
- **Alternatives considered:** Draw the entire bubble and text on Canvas; use only a rounded rectangle with no tail; split the component across multiple Kotlin files.
- **Why chosen:** Native Text retains text layout, accessibility and font scaling; a custom Shape provides the required tail without drawing text manually; one file matches the user's editability requirement.
- **Consequences/trade-offs:** Tail geometry is custom and needs visual verification against the intended reference. CHG-001 path was not visibly protruding; CHG-002 corrected the geometry. This is an independently implemented approximation of the visible design, not WhatsApp's proprietary source code. No new dependency is required.
- **Related Change/Feature IDs:** CHG-001, FEAT-003.
- **Review trigger:** User visual feedback, Tail geometry mismatch, grouping requirements or future reusable-library extraction.

### ADR-006 — Keep bubble implementation in a dedicated Kotlin file
- **Date:** 2026-12-01
- **Status:** Accepted
- **Context/problem:** User wants to edit the bubble independently without making MainActivity large.
- **Decision:** Keep all bubble code, custom Shape, demo screen and previews in `IncomingMessageBubble.kt`; MainActivity remains a small Activity host.
- **Why chosen:** Clear separation while preserving the user's one-file customization requirement for the bubble.
- **Related:** CHG-002, FEAT-003.

## Decision entry template

### ADR-XXX — Decision title
- **Date:**
- **Status:** Proposed / Accepted / Superseded / Rejected
- **Context/problem:**
- **Decision:**
- **Alternatives considered:**
- **Why chosen:**
- **Consequences/trade-offs:**
- **Related Change/Feature IDs:**
- **Review trigger:**

Significant architecture, storage, security, navigation, networking, dependency and data migration choices এখানে record করুন।


### ADR-007 — Derive incoming bubble maximum width from parent constraints
- **Date:** 2026-12-01
- **Status:** Accepted
- **Context/problem:** A fixed Dp maximum width is not robust across different chat-pane sizes, split-screen, orientation changes and larger windows. A percentage should apply to the usable chat content area, not the physical device display.
- **Decision:** Use Compose `BoxWithConstraints` to read the parent-provided width and choose a maximum-width fraction by available-width tier: 0.88 below 600dp, 0.72 below 840dp, 0.60 below 1200dp, and 0.52 at/above 1200dp. Apply it with `widthIn(max = ...)`; do not force the bubble to occupy that width.
- **Alternatives considered:** Fixed `Dp` maximum; one constant fraction at every width; forcing every bubble to fill a percentage of the chat area.
- **Why chosen:** Responsive to the actual available layout space; short messages remain compact, while long messages wrap at an adaptive limit. Lower fractions on wider layouts reduce excessively long text lines.
- **Consequences/trade-offs:** The fractions and thresholds are project design heuristics, not Android-mandated values, and should be visually reviewed on real target layouts. The parent must provide bounded width constraints corresponding to the chat-content area.
- **Related Change/Feature IDs:** CHG-004, FEAT-003.
- **Review trigger:** Screenshot/device feedback, chat-pane width changes, or observed line-length/readability problems.


### ADR-008 — Keep message wrapping independent from timestamp placement
- **Date:** 2026-12-01
- **Status:** Accepted
- **Context/problem:** WhatsApp reference screenshots show timestamp beside the final message line when the full timestamp fits in the remaining horizontal space; otherwise timestamp moves to a new line. The message's final word must not be pushed to another line merely to make room for timestamp.
- **Decision:** Measure the message Text at its normal available width first. Use its final visual line geometry to place the complete timestamp beside that line only when it fits with a small gap; otherwise place timestamp alone on a right-aligned additional line. The additional line increases bubble height.
- **Alternatives considered:** Always place timestamp in a separate Column row; include timestamp as an inline placeholder that participates in text wrapping; reserve timestamp width before measuring the message.
- **Why chosen:** It preserves message word wrapping while matching the two distinct timestamp-fit cases in the user's reference screenshot.
- **Consequences/trade-offs:** The custom Layout depends on TextLayoutResult geometry and needs visual verification for font scaling, explicit newlines, long timestamps and narrow widths. Message and timestamp remain native Compose Text; no dependency is added.
- **Related Change/Feature IDs:** CHG-005, FEAT-003, ADR-005.
- **Review trigger:** User screenshot/device feedback or observed text baseline, RTL, font-scale or width-edge issues.


### ADR-009 — Use SubcomposeLayout for current-pass timestamp geometry
- **Date:** 2026-12-01
- **Status:** Accepted
- **Context/problem:** The initial CHG-005 implementation stored TextLayoutResult in Compose state and placed timestamp immediately after the final glyph. This could use stale geometry after constraints changed and did not consistently align timestamp to the content's right edge.
- **Decision:** Use SubcomposeLayout to measure native message Text first and capture its TextLayoutResult during the same measure pass; then measure timestamp and place it at the content's right edge. A one-line bubble can expand naturally for timestamp; multi-line message width is retained and timestamp moves to a separate right-aligned line when the full timestamp does not fit.
- **Alternatives considered:** Keep a state-backed regular Layout; draw text manually; combine timestamp into the message's wrapping text.
- **Why chosen:** Keeps both elements as native Compose Text, avoids stale state-based line geometry, and maintains the user's constraint that timestamp must not force message words to wrap earlier.
- **Consequences/trade-offs:** SubcomposeLayout adds layout complexity and needs visual checks for explicit newlines, font scaling, RTL, very narrow widths and long metadata.
- **Related Change/Bug/Feature IDs:** CHG-006, BUG-001, FEAT-003, ADR-008.


### ADR-010 — Reconstruct incoming tail from supplied SVG path
- **Date:** 2026-12-03
- **Status:** Accepted
- **Context/problem:** The earlier Compose tail was an independent approximation. The user supplied an HTML reference whose incoming bubble defines a precise 8×13 SVG path and asked to use it as the visual reference.
- **Decision:** Recreate the SVG path's original line and cubic Bézier coordinates inside the existing single Compose Shape. Scale the path independently to configurable tailWidth/tailHeight, attach it directly to the bubble body, and use the reference's square top-left body corner. Default tail dimensions become 8dp × 13dp and body corner radius 12dp.
- **Alternatives considered:** Keep the previous approximate curve; embed the SVG as a separate image; create a separate drawable resource.
- **Why chosen:** A native Compose Path keeps the component self-contained, scalable, theme-compatible and continuous with the body; message and timestamp remain native Compose Text.
- **Consequences/trade-offs:** This reproduces the supplied reference geometry, not verified proprietary WhatsApp source. Visual equivalence still requires CodeAssist Preview/device comparison. Non-uniform scaling is allowed when custom tail dimensions do not preserve the 8:13 aspect ratio.
- **Related Change/Feature IDs:** CHG-008, FEAT-003, ADR-005.
- **Review trigger:** User screenshot feedback, tail attachment artifacts, custom dimension behavior or RTL support.


**Implementation note (FIX-004, 2026-12-03):** The source SVG curve is traversed in reverse when joined to the body boundary, so its Bézier control points are reversed in the Compose cubic segment. This preserves the exact same curve geometry.
