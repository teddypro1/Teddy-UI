# Teddy-UI — Build History 01

এই ফাইলে সর্বোচ্চ ১০টি confirmed successful app build থাকবে। Build number global sequence অনুসরণ করবে।

## Build log

### Build #01 — Initial Incoming Message Bubble implementation
- **Date:** 2026-12-01
- **Change ID(s):** CHG-001
- **Code commit message:** CHG-001 Fix Compose system theme import (bubble implementation initially added in preceding CHG-001 commit)
- **Code commit SHA:** `be947f518d15e02dcff574755f77ee623f421ae1`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`
- **Purpose / previous → new behavior:** Starter Greeting replaced by a WhatsApp-inspired incoming message bubble demo.
- **Implementation summary:** Native Compose text and layout; custom top-left bubble Shape.
- **CodeAssist Build result:** Passed (user-confirmed)
- **Exact commit tested:** `e5175fcc39686b923d7b457a5789ec2e644adc6a` (docs-only HEAD; CHG-001 source unchanged)
- **Compose Live Preview:** Not confirmed
- **Device/Emulator test:** Not confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** User subsequently reported tail was not visible; corrected in CHG-002.
- **Next task:** Build and visually inspect CHG-002.

### Build #02 — Visible top-left tail and dedicated bubble file
- **Date:** 2026-12-01
- **Change ID(s):** CHG-002
- **Code commit message:** CHG-002 Move incoming bubble to dedicated file and fix top-left tail
- **Code commit SHA:** `24fe10251497082620f37d1192d39c473f7abb0b`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/MainActivity.kt`; `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Purpose / previous → new behavior:** Extracted bubble implementation from MainActivity and corrected the tail so it visibly protrudes from the top-left.
- **Implementation summary:** Dedicated bubble source file; custom Shape reserves tail space and draws the outward tail.
- **CodeAssist Build result:** Passed (user-confirmed)
- **Exact commit tested:** `c301888575a136b0a476c7757291ddd4664e4ecc` (documentation-only commit after CHG-002 source; CHG-002 code unchanged)
- **Compose Live Preview:** Not confirmed
- **Device/Emulator test:** Not confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** User reports the tail is now visible; requested a straight upper edge, addressed in CHG-003.
- **Next task:** Pull and Build CHG-003; inspect tail edge and timestamp position.

**Count: 2/10 confirmed successful app builds.**

## Entry template

### Build #NN — Short summary
- **Date:**
- **Change ID(s):**
- **Code commit message:**
- **Code commit SHA:**
- **Changed source/config files:**
- **Purpose / previous → new behavior:**
- **Implementation summary:**
- **CodeAssist Build result:** Passed (user-confirmed)
- **Exact commit tested:**
- **Compose Live Preview:** Passed / Failed / Not Run / Not Applicable
- **Device/Emulator test:** Passed / Failed / Not Run / Not Applicable
- **Automated tests:**
- **Known limitations / related Bug IDs:**
- **Next task:**

## File rotation

১০টি confirmed successful build পূর্ণ হলে পরের entry Build-History-02.md-এ যাবে। Master ও README-এর current-history link update করতে হবে। Failed/Pending attempts successful entry হিসেবে গণনা হবে না; সেগুলো TESTING.md-এ থাকবে।
