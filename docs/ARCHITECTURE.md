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
4. IncomingMessageBubble() renders message and timestamp with native Compose Text inside a width-constrained Box. A custom Layout measures message wrapping independently and places timestamp beside the final visual line only when the complete timestamp fits; otherwise it adds a right-aligned timestamp line.
5. IncomingBubbleShape builds a single rounded body plus an outward-protruding top-left tail using Compose Path; the tail's upper edge is straight and level with the bubble top; message text is not Canvas-drawn.
6. Light/Dark Preview functions live alongside the component in IncomingMessageBubble.kt.

## CHG-001 component design

- **File separation:** MainActivity.kt contains only the Activity host; the full editable bubble implementation, demo screen and Preview functions live together in IncomingMessageBubble.kt.
- **Native UI:** Box, BoxWithConstraints, Layout, Text, Modifier.background, widthIn and padding handle layout and text rendering. Message and timestamp remain native Text; MessageWithTimestamp uses TextLayoutResult final-line geometry to place timestamp without changing message wrapping.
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
