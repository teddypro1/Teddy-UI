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
