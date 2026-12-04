# Teddy-UI — Architecture Notes

এই নথি live source inspection-এর ভিত্তিতে architecture বর্ণনা করবে। Planned design ও implemented design আলাদা করে লিখুন।

## Current verified project facts

- **Language:** Kotlin
- **UI framework:** Jetpack Compose
- **UI library:** Material 3 (documented project setup)
- **Namespace/package:** com.teddy.ui.design
- **Activity:** MainActivity
- **Main source:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt
- **Module config:** app/module.toml
- **Manifest:** app/src/main/AndroidManifest.xml
- **Resources:** app/src/main/res/

## Current source layout

```text
app/
├── module.toml
├── proguard-rules.pro
└── src/main/
    ├── AndroidManifest.xml
    ├── kotlin/com/teddy/ui/design/
    │   ├── MainActivity.kt  # Minimal Activity host
    │   └── IncomingMessageBubble.kt  # Bubble component, custom Shape, demo screen and previews
    └── res/
        ├── drawable/
        ├── mipmap/
        ├── mipmap-anydpi-v26/
        └── values/
```

## Current MainActivity flow (CHG-009)
1. MainActivity.onCreate() calls enableEdgeToEdge().
2. Compose content is installed through `setContent { MaterialTheme { ChatListPrototypeScreen() } }`.
3. ChatListPrototypeScreen owns only local Compose state for the sample conversations, search query, selected bottom tab, Light/Dark theme, bounds-inspector toggle and active tick state.
4. ChatListPrototypeRow renders each 48dp avatar, contact name, timestamp, status vector, optional media glyph, preview and unread badge. Row taps cycle the selected sample chat's local state.
5. WhatsAppTick parses the supplied 16×15 SVG path data into an ImageVector. Pending uses the clock path, Sent uses the single-tick path, Delivered/Read use the double-tick path; Read uses the chat-list blue tint.
6. Tick State Lab directly changes the first sample row, including Unread 1 and Unread 12 to inspect circle-versus-pill badge geometry.
7. Search, bottom tabs, theme and layout bounds are interactive. No production repository, backend, auth, persistence, Realtime or read-receipt mutation is present.

## CHG-001 component design

- **File separation:** MainActivity.kt contains only the Activity host; the full editable bubble implementation, demo screen and Preview functions live together in IncomingMessageBubble.kt.
- **Native UI:** Box, BoxWithConstraints, Layout, Text, Modifier.background, widthIn and padding handle layout and text rendering. Message and timestamp remain native Text; MessageWithTimestamp uses SubcomposeLayout and current TextLayoutResult final-line geometry to right-align timestamp without changing multi-line message wrapping.
- **Custom geometry:** `IncomingBubbleShape` returns an Outline.Generic Path containing the body and outward top-left tail as one silhouette. CHG-002 adds explicit tail space and reserves matching content padding; CHG-003 makes the tail's upper edge straight.
- **Responsive sizing (CHG-004):** `BoxWithConstraints` reads the available parent width. The bubble's maximum width uses adaptive fractions (0.88 / 0.72 / 0.60 / 0.52) across increasing width tiers; `widthIn(max = ...)` caps growth without forcing short messages to fill the available width. The parent should provide bounded constraints for the chat-content area.
- **Customization:** The Composable exposes message, timestamp, colors, cornerRadius, tailWidth, tailHeight and padding parameters. Maximum width is derived from parent constraints rather than a fixed Dp argument.
- **Dependencies:** No dependency or module configuration change.
- **Verification:** CHG-002 Build #2 confirmed successful by user. CHG-004 is the latest source update; its Build, Preview and device result are pending.

## Architecture not yet established

Inspected starter source does not establish dedicated layers/modules for Navigation, ViewModel/state holders, Repository/data layer, networking/API, local persistence/database, dependency injection or authentication. Do not document these as implemented until actual source/configuration exists.

## Update rules

Source structure বদলালে tree ও responsibility/dependency direction update করুন। নতুন library/version যোগ হলে reason লিখুন। Secret বা signing configuration এখানে রাখবেন না।


## CHG-005 timestamp layout
- `MessageWithTimestamp` is a private custom Compose `Layout` in the same component file.
- Message Text is measured at the available content width without reserving space for timestamp, preserving natural word wrapping.
- The final visual line's right edge and bottom are read from `TextLayoutResult`.
- If the complete timestamp plus a 4dp gap fits after that edge, timestamp is placed beside the final line and bottom-aligned to it. Otherwise it is placed on its own next line, aligned to the content end, increasing bubble height.
- Both elements remain native Compose Text; no Canvas text drawing and no new dependency.
- This models the user's WhatsApp screenshot behavior as an independent UI implementation, not WhatsApp source.
- **Verification:** CHG-005 Build, Preview and device behavior are pending user confirmation.


## CHG-006 timestamp measurement correction
- `MessageWithTimestamp` now uses `SubcomposeLayout` rather than a regular `Layout` plus remembered state.
- The message Text is subcomposed and measured first; its `TextLayoutResult` is captured during that measure pass, avoiding stale remembered geometry when parent width changes.
- Timestamp is positioned against the right edge of the content width, not immediately after the final glyph.
- For one-line text, the bubble may expand naturally to include the timestamp if the parent's maximum width permits it.
- For multi-line text, the established message width is retained; the complete timestamp plus a 4dp gap must fit after the final line's right edge or it moves to its own right-aligned line.
- The timestamp uses a 16sp line height to keep the extra metadata row aligned with the message line rhythm.
- Demo message explicit newline restored to keep multi-line preview coverage.
- **Verification:** CHG-006 Build/Preview/device remain pending user confirmation.


## CHG-008 — Reference-matched incoming tail geometry

- `IncomingBubbleShape` now traces the user-supplied HTML reference's incoming SVG path in its original 8×13 coordinate space: `M1.533 2.568 L8 11.193 V0 H2.812 C1.042 0 0.474 1.156 1.533 2.568 Z`.
- The path is scaled to the public `tailWidth` and `tailHeight` parameters and joined directly to the rounded body as one `Path`; the body top-left corner is square.
- Default dimensions are tail 8dp × 13dp and corner radius 12dp. Existing content padding still reserves the tail width; adaptive max width and timestamp measurement are unchanged.
- **Code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea`.
- **Verification:** Build and visual comparison pending user confirmation.

- **Curve direction correction (FIX-004):** When traversing the source SVG cubic segment in reverse to form the unified body outline, the two Bézier control points are reversed as well. Latest code commit: `cd1f169fcdec7df80558edbbeb44e90457931eea`.


## CHG-009 — Interactive Chat List prototype architecture
- **Entry point:** MainActivity hosts `ChatListPrototypeScreen()`; it remains a minimal Activity.
- **State ownership:** `remember { mutableStateListOf(...) }` stores only mock chat rows. Local `mutableStateOf` values drive query, theme, bounds inspector, selected tab and test-panel status. No ViewModel or repository layer is introduced.
- **Rendering:** Native Compose Row/Column/Text/BasicTextField/Surface and local modifiers render the chat list. Rows use 48dp avatars, 16dp horizontal content padding, 12dp avatar gap and 10dp vertical padding.
- **Tick geometry:** The single, double and pending clock paths are parsed into a 16×15 ImageVector. Tint is selected independently: read-blue `#009DE2` in the list, neutral grey `#667781` in light mode and `#8696A0` in dark mode.
- **Badge geometry:** The outer badge is constrained to a 20dp minimum before its green circular background; horizontal inner padding allows multi-digit values to expand naturally.
- **Interactions:** Row state cycle, direct test chips, search, bottom navigation, theme toggle and layout-bound outlines are all local and reversible.
- **Data boundary:** Sample data only; this prototype must not be connected to production auth, messaging, backend, receipts or persistent storage.
- **Dependencies:** No new dependency or module configuration change.
- **Verification:** CHG-009 Build, Preview and device interaction are pending user confirmation.

## CHG-010 — Production-matched Chat List and Chat Screen lab

- **Entry point:** `MainActivity` now hosts `TeddyMessagingLabScreen()`.
- **Chat List:** The screen uses local mock conversations and mirrors the current Teddy-WebApp structure: 56dp header, 46dp search field, 76dp conversation rows, 48dp avatars, delivery indicators, unread badges, New Chat FAB and account/cache privacy footer.
- **Chat Screen:** The lab composes the existing UI-only `ChatHeader`, `ChatWallpaper`, `IncomingMessageBubble` and `OutgoingMessageBubble` components with a local message list and the production-sized composer. It includes bottom anchoring, viewport-shrink compensation, the latest-message chevron and the subtle scrollbar.
- **Mock interactions:** Sending appends a local PENDING message. The Chat Header menu exposes hidden-by-default state controls for PENDING, SENT, DELIVERED, READ, simulated incoming messages, typing and online/offline status. The Chat List menu exposes sample delivery and unread-count states.
- **Data boundary:** This lab has no Supabase, authentication, repository, network, Realtime, FCM or persistent-storage integration. All messages and state changes exist only in Compose memory and reset when the app process restarts.
- **Scope:** No new production messaging capability is introduced. Attachment, camera, voice and New Chat actions remain UI-only placeholders, consistent with the current production UI's unfinished composer actions.
- **Verification:** Source and branch content verified after commit. Android Build, device rendering, keyboard behavior and interaction testing remain pending user confirmation.

## CHG-011 — Keyboard stability and Kotlin source consolidation

- Current source layout: `MainActivity.kt` hosts `TeddyMessagingLabScreen()`; `MessagingLabScreen.kt` contains the interactive mock Chat List, Chat Screen, composer and local state; `MessagingLabComponents.kt` groups reusable header, wallpaper, message bubbles, date separator and privacy notice; `PrototypeScreens.kt` groups the retained standalone UI experiments and their previews.
- Keyboard behavior: Removed the second pixel-based `scrollBy()` adjustment that competed with the viewport resize caused by `imePadding()`. The chat list now performs one bottom re-anchor when the IME becomes visible and the user was already anchored to the latest message. The Activity explicitly requests `adjustResize`.
- Data boundary: Still a UI-only mock. No production app, Supabase, authentication, persistence, networking or realtime behavior changed.
- Compilation note: Consolidating source files is an organization/maintenance change; it is not claimed as a Kotlin compile-time optimization. Build performance still depends on Gradle/Kotlin incremental compilation, dependency graph and CodeAssist environment.
- Verification: Source tree and changed file contents are verified after commit. Android Build, keyboard animation, composer visibility and device interaction require user verification.

## CHG-012 — Focused Chat List / Chat Screen UX pass

- Teddy-UI is limited to the integrated Chat List and Chat Screen flow plus reusable components required by those screens. Removed standalone `PrototypeScreens.kt` experiments and the isolated incoming-bubble demo/preview.
- Added system Back navigation from Chat Screen to Chat List, clearer empty-search feedback, a full-size search clear target, accessible labels for composer controls, and larger composer touch targets.
- Replaced the misleading local-cache encryption footer with an accurate UI-preview / in-memory-data note. Unconnected call, attachment, camera and voice actions now provide explicit preview feedback rather than appearing to launch real features.
- Consolidated new-message and keyboard scroll positioning into one effect to avoid competing scroll jobs; bottom detection uses a density-aware threshold.
- Teddy-WebApp production code, backend and messaging logic remain untouched. Device Build and interaction verification remain with the user.
