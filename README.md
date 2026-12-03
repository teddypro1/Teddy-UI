# Teddy-UI

**Teddy-UI is the UI/UX experimentation and testing lab for the Teddy project.** It is not the production application.

The main application is maintained in [Teddy-WebApp](https://github.com/teddypro1/Teddy-WebApp). New interface ideas are prototyped and reviewed here first, then deliberately adapted and implemented in Teddy-WebApp after acceptance.

## Official role

Use this repository to prototype and refine Compose components; experiment with layout, typography, spacing, colors, shapes and responsive behavior; test interactions, animations and visual states; and build isolated demo screens and previews.

Do not use this repository as a second production app. Keep production backend, database, authentication, business logic, user data and privileged credentials in Teddy-WebApp and its approved backend services. Prefer mock/sample data and isolated preview state here.

## Current project

- **Platform:** Android
- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Design system:** Material 3
- **Namespace:** `com.teddy.ui.design`
- **Main source:** `app/src/main/kotlin/com/teddy/ui/design/`
- **Working branch:** `main`

The current prototype includes a WhatsApp-inspired incoming message bubble with adaptive width, native Compose text, measured timestamp placement, a custom top-left tail, and Light/Dark previews. This describes the UI prototype only; it does not represent a complete messaging application.

## Standard workflow

1. Create the UI/UX experiment in Teddy-UI.
2. Pull the latest `main` and Build after source/configuration changes.
3. Inspect Live Preview or run on a device as appropriate.
4. Refine until the intended visual and interaction behavior is accepted.
5. Port the accepted component/behavior into Teddy-WebApp, adapting it to the Main App's theme, architecture, real state and data flow.
6. Verify and document the Main App implementation separately.

A successful Build is not the same as visual or runtime acceptance. Record each verification type independently.

## Documentation

- [Shared Repository Strategy](docs/REPOSITORY_STRATEGY.md)
- [Master Documentation](docs/MASTER_DOCUMENTATION.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Development Workflow](docs/DEVELOPMENT_WORKFLOW.md)
- [Documentation Hub](docs/README.md)

[Teddy-WebApp — Main Application Repository](https://github.com/teddypro1/Teddy-WebApp)
