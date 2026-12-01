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

## 2. Live repository baseline (verified 2026-12-01)

- **Repository:** teddypro1/Teddy-UI; visibility: Public; branch: main
- **Latest inspected code HEAD before this docs sync:** be947f518d15e02dcff574755f77ee623f421ae1 — CHG-001 Fix Compose system theme import
- **Documentation sync commit:** ebf1d31829bf3d223995dde32e2479b188e3ee85 — DOC-005 Record CHG-001 incoming bubble implementation
- **Initial feature code commit:** 5e16e9cdcad8d7578496e1a9f2bd4e524bd99dfa — CHG-001 Add single-file incoming message bubble with top-left tail
- **Latest code commit:** be947f518d15e02dcff574755f77ee623f421ae1
- **Current source:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt
- **Current source file blob:** 2b14375bce510658511aa113e6b8e8dee4dcf1e7
- **Source observation:** MainActivity now displays the Incoming Message Bubble demo. The component, custom top-left-tail Shape, Light/Dark previews and demo screen are all in this single Kotlin file.
- **Build status:** CodeAssist Build not run / not user-confirmed.
- **Compose Preview status:** Not confirmed.
- **Device/Emulator status:** Not confirmed.
- **Release status:** No release recorded.

এই section সর্বশেষ docs sync-এর আগে verified snapshot। নতুন chat-এ live main HEAD ও source পুনরায় inspect করতে হবে।

## 3. Current project dashboard

### Completed
- [x] Repository, source tree ও current MainActivity inspect করা হয়েছে।
- [x] প্রথম documentation set তৈরি হয়েছিল।
- [x] Expanded documentation hub ও tracking framework তৈরি করা হচ্ছে।

### In progress / not verified
- [ ] এই documentation upgrade-এর পর CodeAssist-এ Pull।
- [x] প্রথম meaningful app UI change (Incoming Message Bubble) GitHub-এ implement করা হয়েছে; verification pending।
- [ ] CodeAssist Build verification।
- [ ] Device/Emulator verification।

### Current app feature
**FEAT-003 — WhatsApp-inspired Incoming Message Bubble**
- Single source file: `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`
- Custom rounded Bubble Shape with a curved **top-left tail**.
- Native Compose Text for message and timestamp; Light/Dark color handling.
- Customization parameters: colors, maximum width, corner radius, tail width/height and padding.
- Code is committed; CodeAssist Build, Preview and device verification are pending.

### Next action
CodeAssist → Source Control → Pull, then Build. After a successful Build, inspect the Light/Dark Compose Previews and run the app to verify the bubble tail, wrapping and timestamp.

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

প্রতি history file-এ সর্বোচ্চ ১০টি user-confirmed successful app build থাকবে। Current file: [Build-History-01](build-history/Build-History-01.md), এখন 0/10।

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

**Immediate next action:** সর্বশেষ code ও documentation commits CodeAssist-এ Pull করুন। Kotlin/Compose source পরিবর্তিত হয়েছে, তাই Pull-এর পর CodeAssist Build আবশ্যক। Build সফল হলে Light/Dark Preview এবং device run-এ Tail-এর অবস্থান, text wrapping ও timestamp যাচাই করুন। User confirmation না পাওয়া পর্যন্ত verification Pending থাকবে।
