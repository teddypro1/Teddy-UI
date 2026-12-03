# Teddy-UI — Feature Registry

প্রতিটি user-facing capability বা বড় technical capability-এর স্থায়ী Feature ID থাকবে। Evidence ছাড়া status উন্নীত করা যাবে না।

## Status definitions

- Planned — scope/idea লেখা, implementation শুরু হয়নি।
- In Progress — implementation চলছে।
- Implemented-Unverified — code আছে, verification নেই।
- Verified — acceptance criteria ও প্রয়োজনীয় verification evidence পূরণ।
- Deprecated — আর ব্যবহার হবে না; replacement উল্লেখ করতে হবে।

## Feature inventory

### FEAT-001 — Starter Greeting Screen
- **Status:** Implemented-Unverified
- **Source:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt
- **Behavior:** Greeting("World") call থেকে greeting text দেখায়।
- **Acceptance:** app launch হলে greeting UI render করে।
- **Verification:** Build/Preview/device — Not confirmed.
- **Notes:** বর্তমান starter UI; পরবর্তী task-এ screen পরিবর্তিত হতে পারে।

### FEAT-002 — Centered Click Me Button with Toast
- **Status:** Planned
- **Purpose:** Main screen-এ centered interactive button।
- **Acceptance criteria:**
  1. Screen content safe drawing area-র মধ্যে centered।
  2. Button label Click Me।
  3. Tap করলে Toast text Hello from Teddy-UI!।
  4. Existing package ও dependency setup মেনে Compose implementation।
- **Expected source:** app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt
- **Verification:** CodeAssist Build; তারপর Live Preview বা device run-এ visual/interaction check।
- **Related:** Master-এর next task।

### FEAT-003 — WhatsApp-inspired Incoming Message Bubble
- **Status:** Implemented-Unverified
- **Purpose:** একটি reusable ও user-customizable Incoming Message Bubble তৈরি করা, যা WhatsApp-এর classic received-message appearance অনুসরণ করে।
- **Source:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`; demo and previews are in the same file. MainActivity is only the host.
- **Behavior:** Bubble body থেকে বাইরে বের হওয়া top-left tail; tail-এর upper edge bubble top-এর সঙ্গে straight; rounded body; native message text এবং adaptive final-line timestamp; system Light/Dark default colors; long text wrapping.
- **Acceptance criteria:**
  1. Bubble-এর Tail top-left-এ থাকবে, body bounds-এর বাইরে দৃশ্যমানভাবে protrude করবে এবং Body-এর সঙ্গে একটানা Shape হবে; CHG-008-এ supplied 8×13 SVG path-এর curve অনুসরণ করবে।
  2. Message ও timestamp native Compose Text হিসেবে render হবে।
  3. Message নিজের available width অনুযায়ী timestamp ছাড়াই wrap হবে; timestamp শেষ visual line-এর অবশিষ্ট জায়গায় পুরোটা ধরলে সেখানেই বসবে, না ধরলে একাই নতুন right-aligned line-এ যাবে। Timestamp-এর কারণে message-এর শব্দ নতুন line-এ সরে যাবে না।
  4. Message content parent chat-area width থেকে responsive maximum width পাবে; short message natural width-এ থাকবে এবং দীর্ঘ message সেই সীমায় wrap করবে।
  5. Light ও Dark color variants থাকবে.
  6. Corner radius, tail dimensions, padding ও colors function parameters থেকে পরিবর্তনযোগ্য হবে; maximum width fixed Dp নয়, parent width অনুযায়ী adaptive হবে.
  7. সব app implementation একটিমাত্র `.kt` ফাইলে থাকবে; নতুন dependency লাগবে না।
  8. CodeAssist Build, Preview এবং device verification সফল হলে তবেই Verified হবে.
- **Related:** CHG-001, CHG-004, CHG-005, CHG-006, BUG-001, ADR-005, ADR-007, ADR-008.
- **Build:** Build #1 (CHG-001), #2 (CHG-002), #3 (CHG-004), #4 (FIX-003), and #5 (CHG-007) successful (user-confirmed). CHG-008 is the current source update and requires a new Build.
- **Preview / device:** Not confirmed.
- **Responsive width (CHG-004):** 88% / 72% / 60% / 52% of bounded parent width across increasing width tiers; these are project heuristics. Parent should represent the usable chat-content area.
- **Next action:** Pull CHG-008 → Build → inspect the supplied SVG-matched top-left tail, then regression-check timestamp fit/overflow and adaptive width.

## Feature entry template

### FEAT-XXX — Feature name
- **Status:**
- **Purpose / user flow:**
- **Acceptance criteria:**
- **Source files:**
- **Dependencies:**
- **Related Change/Bug/Decision IDs:**
- **Verification evidence:**
- **Known limitations:**
- **Next action:**


**CHG-008 update:** Incoming tail now follows the supplied HTML reference's SVG curve; visual verification pending. Code commit: `cd1f169fcdec7df80558edbbeb44e90457931eea`.

**FIX-004:** Corrected the reversed Bézier control-point order in the SVG-derived incoming tail. Latest source commit: `cd1f169fcdec7df80558edbbeb44e90457931eea`; Build/Preview pending.


### FEAT-004 — Chat Header Presence Subtitle Prototype
- **Status:** Implemented-Unverified
- **Purpose / user flow:** Prototype the missing Online / Last seen subtitle in the existing individual-chat header without rebuilding the already implemented base header in Teddy-WebApp.
- **Source files:** `app/src/main/kotlin/com/teddy/ui/design/ChatHeaderStatusPrototype.kt`; hosted by `MainActivity.kt`.
- **Acceptance criteria:**
  1. Preserve the existing header's core structure: back action, avatar, display name, video call, voice call and overflow menu.
  2. Add a single-line presence subtitle below the display name.
  3. Preview both Online and Last seen states.
  4. Keep the prototype isolated from production data and call/backend behavior.
  5. Overflow actions and call controls provide prototype feedback only; no real call or account action is performed.
  6. CodeAssist Build and Live Preview review are required before marking Verified.
- **Verification evidence:** Source committed; CodeAssist Build and Live Preview pending user confirmation.
- **Known limitations:** Presence text is sample state only. No presence subscription, privacy rules, avatar loading or real call integration.
- **Next action:** Pull the Teddy-UI commit, Build, inspect Online and Last seen variants in Live Preview, then approve/refine before production integration.
