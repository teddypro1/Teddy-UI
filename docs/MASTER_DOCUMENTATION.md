# Teddy-UI — Master Documentation

> এটি project dashboard এবং নতুন conversation-এর handover entry point। কাজ শুরুর আগে live GitHub state যাচাই করুন; stale documentation-কে live repository-এর চেয়ে বেশি authoritative ধরে নেবেন না।

## 1. Project identity

- **Repository:** [teddypro1/Teddy-UI](https://github.com/teddypro1/Teddy-UI)
- **Working branch:** main — user অনুমতি না দিলে অন্য branch নয়
- **IDE / workflow:** CodeAssist + GitHub
- **Language / UI:** Kotlin, Jetpack Compose, Material 3
- **Namespace:** com.teddy.ui.design
- **Current Activity:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt
- **Documentation index:** [README](README.md)

### Official repository role

Teddy-UI is the Teddy project's UI/UX Lab. Teddy-WebApp is the Main Application and owns production backend, database, business logic and final UI integration. Follow [Repository Strategy](REPOSITORY_STRATEGY.md).

## 2. Live repository baseline (verified 2026-12-01)

- **Repository:** teddypro1/Teddy-UI; visibility: Public; branch: main
- **Latest app-code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea` — CHG-008 reconstruct incoming tail from supplied 8×13 SVG path
- **Recent user source commits:** `35f892cc7de676d7553220454705d8238dd4a2ec` and `de57047c46fd161677c4f4f94864cccf3f36f0c5` — padding/line-height and timestamp refinements, preserved before CHG-004.
- **Previous app-code baseline:** `47459a4961572399572fecbb4cb3b0eccfcf34b5` — CHG-003 tail/timestamp layout.
- **Current source files:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`, `ChatListPrototype.kt`, and the retained chat-message/bubble prototype files.
- **Source observation:** MainActivity remains a minimal Activity host and now launches `ChatListPrototypeScreen()`; the interactive Chat List and local tick-state lab live in `ChatListPrototype.kt`.
- **Responsive width update:** CHG-004 removes the fixed `maxWidth: Dp` parameter and calculates a maximum width from the bounded parent chat-area width using adaptive fractions.
- **Build status:** Builds #1–#6 are recorded as user-confirmed; CHG-009 is the next app-source change and its Build is pending user verification. CHG-005 was superseded before user Build confirmation.
- **Latest documentation sync:** DOC-019 (interactive Chat List prototype and handover record).
- **Compose Preview / Device:** Not confirmed.
- **Release status:** No release recorded.

এই section সর্বশেষ docs sync-এর সময় verified snapshot। নতুন chat-এ live main HEAD ও source পুনরায় inspect করতে হবে.

## 3. Current project dashboard

### Completed
- [x] Repository, source tree ও current MainActivity inspect করা হয়েছে।
- [x] প্রথম documentation set তৈরি হয়েছিল।
- [x] Expanded documentation hub ও tracking framework তৈরি করা হচ্ছে।

### In progress / not verified
- [x] FIX-003-এর পর user-confirmed Build #4 সম্পন্ন।
- [x] Incoming Bubble implementation এবং dedicated source file GitHub-এ তৈরি।
- [x] CHG-001 Build #1 এবং CHG-002 Build #2 সফল (user-confirmed)।
- [x] CHG-007 Pull ও Build সফল (Build #5, user-confirmed)।
- [ ] CHG-009 interactive Chat List prototype Pull, Build and Live Preview/device interaction review.
- [ ] Device/Emulator verification।

### Current app feature
**FEAT-007 — WhatsApp-style Chat List & Tick State Lab**
- Main source: `app/src/main/kotlin/com/teddy/ui/design/ChatListPrototype.kt`; launch host: `MainActivity.kt`.
- Local sample chat list with search filtering, interactive bottom navigation, Light/Dark toggle and Layout Bounds inspector.
- Tap any chat row to cycle Sent → Delivered → Read → Unread. The Tick State Lab can set Pending, Sent, Delivered, Read, Unread 1 and Unread 12 directly on the first row.
- Uses the supplied tick-vector inspector's exact 16×15 single-tick, double-tick and pending-clock path geometry. Read color in the chat list is `#009DE2`; sent/delivered/pending use the light/dark neutral tick colors.
- Chat-row avatar remains 48dp; row spacing, typography, unread timestamp green, tick/preview gap and unread badge sizing follow the supplied interactive HTML reference. The one-digit badge is constrained to a 20dp circle and naturally widens for multi-digit counts.
- Outgoing preview is content-only; no “You:” prefix is shown.
- **Isolation:** All conversations and state changes are local mock data. No production backend, Supabase, auth, Realtime, persistence or real read-receipt mutation is included.
- **Code commits:** `2552ac9526282d75e39691b9d625e5cc641261cd` and `c98932a9af07d824fbad651d7930805261cc2a1a`.
- **Verification:** CodeAssist Pull/Build, Live Preview and device interaction are pending user confirmation.

### Next action
CodeAssist → Source Control → Pull the CHG-009 commits, then Build. After a successful Build, inspect Live Preview/device behavior for the row tick cycle, unread 1/12 badge geometry, search, theme toggle and bounds inspector. Only after visual/interaction approval should the accepted UI be adapted into Teddy-WebApp.

## 4. Canonical documentation by subject

| Concern | Canonical record |
|---|---|
| Current status / next task | This Master |
| Every meaningful code change | [CHANGELOG](CHANGELOG.md) |
| Feature status and acceptance | [FEATURES](FEATURES.md) |
| Source structure and design | [ARCHITECTURE](ARCHITECTURE.md) |
| Build and test evidence | [TESTING](TESTING.md) + [Build History](build-history/Build-History-01.md) |
| Bugs and fixes | [BUGS](BUGS.md) |
| Decisions and rationale | [DECISIONS](DECISIONS.md) |
| Release/version record | [RELEASES](RELEASES.md) |
| Security/privacy hygiene | [SECURITY](SECURITY.md) |
| Commit/Pull/Build/Preview instructions | [DEVELOPMENT WORKFLOW](DEVELOPMENT_WORKFLOW.md) |

Master-এ summary/status থাকবে; বিস্তারিত canonical file-এ থাকবে। অকারণে একই তথ্য duplicate করবেন না।

## 5. Tracking IDs and status vocabulary

- Change ID: CHG-001, CHG-002 … প্রতিটি meaningful code change-এর জন্য।
- Feature ID: FEAT-001, FEAT-002 …
- Bug ID: BUG-001, BUG-002 …
- Decision ID: ADR-001, ADR-002 …
- Build number: successful build-এর global sequence; প্রতি history file-এ ১০টি।
- Task ID (optional): TASK-001 … বড় task/epic-এর জন্য।

Status:
- Work: Planned / In Progress / Implemented / Blocked / Deferred
- Verification: Not Run / Pending User / Passed / Failed / Not Applicable
- Feature: Planned / In Progress / Implemented-Unverified / Verified / Deprecated
- Bug: Open / Investigating / Fixed-Unverified / Verified / Won't Fix

Implemented মানেই Verified নয়। Code commit হলেই Feature Verified বা Build Passed হয় না।

## 6. Commit and verification rules

1. প্রতিটি meaningful app code change focused commit পাবে এবং Change ID থাকবে।
2. Code commit-এর পর docs sync commit হবে—Changelog, Master ও প্রভাবিত Feature/Architecture/Bug/Test record update করে। Code SHA এবং docs SHA আলাদা করে লিখতে হবে।
3. প্রতিটি commit-এর পর CodeAssist-এ Pull করতে user-কে বলতে হবে।
4. Pull-এর পর change type অনুযায়ী সঠিক action:
   - Kotlin/UI/resource/manifest/dependency/build-config পরিবর্তন → CodeAssist Build; UI হলে Build সফল হওয়ার পর Live Preview বা device run।
   - শুধু documentation/Markdown → Pull করে document review; app Build দরকার নেই।
   - Preview-only UI iteration, যেখানে নতুন code commit নেই এবং project আগে build হয়েছে → Live Preview; Preview error হলে Build।
   - Build system/dependency/manifest/resource/Kotlin source change হলে Live Preview একা যথেষ্ট নয়; Build আবশ্যক।
5. User যা নিশ্চিত করেছেন শুধু সেটুকুই Passed লিখুন। GitHub commit দেখে CodeAssist Build/Preview হয়েছে ধরে নেবেন না।
6. Build fail হলে error/log, affected commit, fix ও retest নথিভুক্ত করুন; সফল Build History-তে গণনা নয়।
7. Device test, Emulator test, Compose Preview এবং Build আলাদা evidence।
8. Docs-only commit Build History-তে গণনা হবে না।

## 7. Build History policy

প্রতি history file-এ সর্বোচ্চ ১০টি user-confirmed successful app build থাকবে। Current file: [Build-History-01](build-history/Build-History-01.md), এখন 5/10 (Build #1–#5 user-confirmed)।

একটি entry-র জন্য দরকার: meaningful code commit/SHA, CodeAssist Build success-এর user confirmation, changed files, purpose, implementation summary, date/number, Preview/device status, known issue ও next step।

Failed/pending attempt [TESTING.md](TESTING.md)-এ থাকবে। ১০টি পূর্ণ হলে next numbered file তৈরি করে README ও Master link update করুন।

## 8. Mandatory handover checklist for every new chat

কাজ শুরুর আগে:
1. এই Master, README, Development Workflow, Changelog, Features, current Build History পড়ুন।
2. Live GitHub main HEAD, recent commits, tree এবং relevant source inspect করুন।
3. Docs বনাম live code mismatch হলে live source-কে সত্য ধরে docs reconcile করুন।
4. Existing IDs, pending changes, user feedback, Build/Test status ও next task বুঝুন।
5. Scope ছোট রাখুন; unrelated user code overwrite করবেন না।

কাজের পর:
1. Changed files ও diff যাচাই করুন।
2. Code commit ও documentation sync commit তৈরি করুন (যেখানে প্রযোজ্য)।
3. SHA, commit message, Change ID, Feature status ও next task লিখুন।
4. CodeAssist Pull নির্দেশ দিন।
5. Change অনুযায়ী Build অথবা Live Preview/device verification নির্দেশ দিন।
6. User confirmation না পাওয়া পর্যন্ত verification Pending রাখুন।
7. GitHub-এ final docs ও HEAD fetch করে যাচাই করুন।

## 9. Additional quality gates

- **No silent scope creep:** নতুন feature/dependency যোগের আগে goal ও impact যাচাই করুন।
- **Dependency discipline:** version, reason, compatibility ও build result নথিভুক্ত করুন।
- **Security:** token, password, keystore, signing key বা private data docs/commit-এ নয়। Secret leak হলে credential rotate করতে হবে। [Security & Privacy](SECURITY.md) অনুসরণ করুন। Repository public থাকলে commit metadata-ও public; future commit-এ private email প্রকাশ না করতে GitHub noreply email ব্যবহার করুন।
- **Data safety:** storage/network/auth change-এ failure, offline, permission ও data-loss scenario বিবেচনা করুন।
- **Accessibility:** interactive UI-তে semantics, content description, touch target, contrast ও font scaling বিবেচনা করুন।
- **Responsive UI:** screen size, orientation ও system bars প্রাসঙ্গিক হলে যাচাই করুন।
- **Regression awareness:** shared component/navigation বদলালে পুরোনো feature পুনরায় পরীক্ষা করুন।
- **No fabricated evidence:** Build/test/release/security claim evidence-ভিত্তিক হবে।
- **Reversible changes:** বড় refactor-এর আগে risk, rollback ও migration impact নথিভুক্ত করুন।

## 10. History and immediate next action

Initial app source baseline: First Commit, SHA 48c71c35a5ff38c593061709101327be9b51d93c। Initial docs commits: 6ad0e74, 07d1d69, b4a0d18 (পূর্ণ SHA Git history-তে)। এগুলো documentation commits, app build নয়।

**Immediate next action:** CHG-004 code ও docs commits CodeAssist-এ Pull করুন, তারপর Build করুন। Build সফল হলে narrow/medium/wide chat-area width-এ short ও long message bubble-এর natural sizing এবং wrapping যাচাই করুন।


## CHG-008 source-reference update (2026-12-03)

- Gemini Canvas HTML reference has been inspected; its incoming tail uses an SVG viewBox of 8×13 and a specific cubic Bézier path.
- Android source now reproduces that path in the existing Compose Shape. Defaults: tail 8dp × 13dp; corner radius 12dp.
- **Code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea`.
- **Verification:** Build and Live Preview pending user confirmation.


- **CHG-008 geometry correction:** Reversed the cubic Bézier control-point order when tracing the SVG curve from body attachment toward the tail tip. Latest source commit: `cd1f169fcdec7df80558edbbeb44e90457931eea`. Build/Preview pending.


## Repository strategy

The official roles, boundaries, promotion gate and cross-repository workflow are defined in [Repository Strategy](REPOSITORY_STRATEGY.md). Teddy-UI remains a standalone UI/UX lab; it is not a production runtime dependency.
