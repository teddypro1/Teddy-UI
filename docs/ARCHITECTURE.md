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

## Current MainActivity flow (observed after CHG-001)

1. MainActivity.onCreate() calls enableEdgeToEdge().
2. Compose content is installed through setContent { IncomingBubbleDemoScreen() }, implemented in IncomingMessageBubble.kt.
3. IncomingBubbleDemoScreen selects a chat-like background for system Light/Dark mode and applies safeDrawingPadding().
4. IncomingMessageBubble() renders message and timestamp with native Compose Text inside a width-constrained Box. SubcomposeLayout measures the message and obtains its current TextLayoutResult, then positions timestamp at the content's right edge on the final visual line when it fits; otherwise it adds a right-aligned timestamp line. A one-line bubble can expand naturally to fit metadata.
5. IncomingBubbleShape builds a single rounded body plus an outward-protruding top-left tail using Compose Path; the tail's upper edge is straight and level with the bubble top; message text is not Canvas-drawn.
6. Light/Dark Preview functions live alongside the component in IncomingMessageBubble.kt.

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
