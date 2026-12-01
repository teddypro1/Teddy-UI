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
    │   └── MainActivity.kt  # Activity, demo screen, incoming bubble, custom Shape and previews
    └── res/
        ├── drawable/
        ├── mipmap/
        ├── mipmap-anydpi-v26/
        └── values/
```

## Current MainActivity flow (observed after CHG-001)

1. MainActivity.onCreate() calls enableEdgeToEdge().
2. Compose content is installed through setContent { IncomingBubbleDemoScreen() }.
3. IncomingBubbleDemoScreen selects a chat-like background for system Light/Dark mode and applies safeDrawingPadding().
4. IncomingMessageBubble() renders the message and timestamp with native Compose Text inside a width-constrained Box.
5. IncomingBubbleShape creates one continuous rounded body and curved top-left tail using Compose Path; the whole message is not Canvas-drawn.
6. IncomingMessageBubbleLightPreview and IncomingMessageBubbleDarkPreview provide visual variants.

## CHG-001 component design

- **Single-file rule:** Activity, demo screen, public bubble Composable, custom Shape and Preview functions all remain in `MainActivity.kt` as requested.
- **Native UI:** Box, Text, Modifier.background, widthIn and padding handle layout and text rendering.
- **Custom geometry:** `IncomingBubbleShape` is the only custom-drawn element. It returns an Outline.Generic Path containing the body and top-left tail as one silhouette.
- **Customization:** The Composable exposes message, timestamp, colors, maxWidth, cornerRadius, tailWidth, tailHeight and padding parameters.
- **Dependencies:** No dependency or module configuration change.
- **Verification:** Source committed; Build, Preview and device result pending user confirmation.

## Architecture not yet established

Inspected starter source does not establish dedicated layers/modules for Navigation, ViewModel/state holders, Repository/data layer, networking/API, local persistence/database, dependency injection or authentication. Do not document these as implemented until actual source/configuration exists.

## Update rules

Source structure বদলালে tree ও responsibility/dependency direction update করুন। নতুন library/version যোগ হলে reason লিখুন। Secret বা signing configuration এখানে রাখবেন না।
