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
4. IncomingMessageBubble() renders native Compose Text and timestamp inside a width-constrained Box.
5. IncomingBubbleShape builds a single rounded body plus an outward-protruding top-left tail using Compose Path; message text is not Canvas-drawn.
6. Light/Dark Preview functions live alongside the component in IncomingMessageBubble.kt.

## CHG-001 component design

- **File separation:** MainActivity.kt contains only the Activity host; the full editable bubble implementation, demo screen and Preview functions live together in IncomingMessageBubble.kt.
- **Native UI:** Box, Text, Modifier.background, widthIn and padding handle layout and text rendering.
- **Custom geometry:** `IncomingBubbleShape` returns an Outline.Generic Path containing the body and outward top-left tail as one silhouette. The prior path did not protrude beyond the body; CHG-002 adds explicit tail space and reserves matching content padding.
- **Customization:** The Composable exposes message, timestamp, colors, maxWidth, cornerRadius, tailWidth, tailHeight and padding parameters.
- **Dependencies:** No dependency or module configuration change.
- **Verification:** Source committed; Build, Preview and device result pending user confirmation.

## Architecture not yet established

Inspected starter source does not establish dedicated layers/modules for Navigation, ViewModel/state holders, Repository/data layer, networking/API, local persistence/database, dependency injection or authentication. Do not document these as implemented until actual source/configuration exists.

## Update rules

Source structure বদলালে tree ও responsibility/dependency direction update করুন। নতুন library/version যোগ হলে reason লিখুন। Secret বা signing configuration এখানে রাখবেন না।
