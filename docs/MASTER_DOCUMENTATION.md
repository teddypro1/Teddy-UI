# Teddy-UI — Master Documentation

> **এই ফাইলই Teddy-UI project-এর primary progress tracker এবং নতুন chat-এর handover document।** নতুন chat শুরু হলে কোনো code change করার আগে এই ফাইলটি এবং এখানে নির্দেশিত Build-History file পড়তে হবে। ব্যবহারকারীকে documentation update করার কথা আবার মনে করিয়ে দিতে বলা যাবে না।

## 1. Project identity

- **Repository:** `teddypro1/Teddy-UI`
- **Repository URL:** https://github.com/teddypro1/Teddy-UI
- **Working branch:** `main` (এই project-এর documented workflow-তে শুধু `main` ব্যবহার করতে হবে)
- **IDE:** CodeAssist
- **App language / UI:** Kotlin, Jetpack Compose, Material 3
- **Namespace:** `com.teddy.ui.design`
- **Current source entry point:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`

## 2. Current repository state

### Latest code commit (source baseline)

- **Message:** `First Commit`
- **Commit SHA:** `48c71c35a5ff38c593061709101327be9b51d93c`
- **Date:** 2026-12-01 11:46:11 UTC
- **Observed source state:** Android app starter structure is present. `MainActivity.kt` currently displays `Greeting("World")` and includes Compose Preview functions.

### Documentation initialization commits

- `6ad0e74bc6f93513a65bf4139de6282793419f54` — added `docs/README.md`.
- `07d1d6966fb27cb47f0b36a1968845daf3b97705` — added `docs/Build-History-01.md`.

At the time this Master Documentation was initialized, the repository HEAD was `07d1d6966fb27cb47f0b36a1968845daf3b97705` on `main`. These documentation-only commits are not counted as app builds.

### Build verification status

**No confirmed successful CodeAssist Build is recorded yet.** The source baseline and documentation commits must not be described as successfully built unless the user confirms the corresponding CodeAssist Build result.

## 3. Current progress

- [x] Teddy-UI GitHub repository inspected.
- [x] Current Android source tree and `MainActivity.kt` inspected.
- [x] Documentation index created at `docs/README.md`.
- [x] Build history file 01 created.
- [ ] First meaningful UI implementation and its CodeAssist Build verification.

## 4. Next planned work

The next planned UI task carried forward from the project discussion is to replace the starter Greeting screen with a simple centered button:

- Button label: `Click Me`
- On click: show Toast text `Hello from Teddy-UI!`
- Implement in the existing `MainActivity.kt` path and preserve the package `com.teddy.ui.design`.
- Use the existing Kotlin + Jetpack Compose + Material 3 project setup.

This is the next planned task, not a completed implementation. After the source change, create a focused commit on `main`, then ask the user to Pull/Build in CodeAssist and report the result.

## 5. Build definition and history rules

For this project, a **Build History entry** means a meaningful code-change commit followed by a successful CodeAssist Build, with that success explicitly confirmed by the user. A commit alone is not a successful build.

1. Keep one file for every 10 confirmed successful builds: `Build-History-01.md`, `Build-History-02.md`, `Build-History-03.md`, and so on.
2. Each entry must be detailed: build number, date, commit message and SHA, changed files, purpose, implementation details, user-confirmed Build result, Preview/device verification state, known limitations, and next steps.
3. Never invent or assume Build success. Until user confirmation, mark it **Pending user confirmation** and do not count it among the 10 successful builds.
4. Failed builds may be noted as failed/pending context in the Master Documentation when useful, but must not be counted as successful Build History entries.
5. Once a Build-History file contains 10 successful entries, stop adding entries to it. Create the next numbered file and update the current-history link in this Master Documentation and `docs/README.md`.
6. Keep the Master Documentation's latest code commit, current status, next plan, and current Build-History link accurate.

## 6. Mandatory assistant workflow for every future chat

**এই নির্দেশনাগুলো স্থায়ী project workflow হিসেবে মানতে হবে:**

1. Before editing code, read this `docs/MASTER_DOCUMENTATION.md`, `docs/README.md`, the current Build-History file, and inspect the live GitHub `main` HEAD plus relevant source files.
2. Work only on `main`; do not create or switch to another branch unless the user explicitly changes this rule.
3. Make focused changes. Do not overwrite unrelated user work or assume an old source path is still current.
4. After every meaningful code commit, update this Master Documentation with the new code commit SHA/message, changed files, current Build status (`Pending user confirmation` until confirmed), and next plan. Do not wait for a later chat to do this.
5. Ask the user to Pull and Build in CodeAssist when a build is needed. Do not claim to have run a CodeAssist Build; GitHub access does not expose the user's IDE Build result.
6. When the user confirms Build Successful, update the current `Build-History-XX.md` with the full entry and update this Master Documentation's latest confirmed build/status. If the user reports a failure, record the failure/pending state in the Master Documentation and fix it before treating the change as successful.
7. After documentation writes, verify the committed file contents and latest GitHub commit. Never report a write as complete without checking the result.
8. Documentation-only commits do not count as app builds and must not be added as successful Build History entries.
9. Do not store passwords, access tokens, private keys, keystore passwords, or other secrets in repository documentation.
10. Preserve the user's requested language preference: normally communicate in Bangla, using English technical terms where useful.

## 7. Current Build-History file

[Build-History-01.md](Build-History-01.md) — currently 0/10 confirmed successful builds.

## 8. Documentation structure

```text
docs/
├── README.md
├── MASTER_DOCUMENTATION.md
└── Build-History-01.md
```

এই structure বড় হলে নতুন history files একই `docs/` folder-এ sequential numbering অনুযায়ী যোগ হবে।