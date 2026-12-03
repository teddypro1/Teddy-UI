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



### Build #03 — Adaptive incoming bubble width (CHG-004)
- **Date:** 2026-12-01
- **Change ID(s):** CHG-004
- **Code commit message:** CHG-004 Add adaptive incoming bubble width
- **Code commit SHA:** `611a52127b1cf731348e1434e558348539383f93`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Purpose / previous → new behavior:** Fixed maximum width was replaced by adaptive maximum width derived from the bounded parent chat-area width.
- **Implementation summary:** Responsive fractions by available-width tier; short messages remain natural width and longer messages wrap within an adaptive maximum.
- **CodeAssist Build result:** Passed (user-confirmed: “Successfully Build Completed!” after CHG-004)
- **Exact commit tested:** CHG-004 code commit `611a52127b1cf731348e1434e558348539383f93` (the confirmation followed the CHG-004 code/docs Pull request sequence; exact IDE HEAD was not separately supplied).
- **Compose Live Preview:** Not confirmed
- **Device/Emulator test:** Not confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** Timestamp placement subsequently revised in CHG-005/CHG-006; BUG-001 remains Fixed-Unverified.
- **Next task:** Pull and Build CHG-006; visually verify timestamp alignment and line-fit/overflow behavior.



### Build #04 — Compose SubcomposeLayout constraints correction (FIX-003)
- **Date:** 2026-12-01
- **Change ID(s):** CHG-006, FIX-002, FIX-003
- **Code commit message:** FIX-003 Clamp custom layout size to Compose constraints
- **Code commit SHA:** `c8c6280423074a732580aca7467f42de303a7dfa`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Purpose / previous → new behavior:** Fixed the two unsupported custom-layout constraint calls after the SubcomposeLayout import corrections.
- **Implementation summary:** Replaced unavailable constrainWidth/constrainHeight calls with min/max range clamping. User confirmed “Successfully Build Completed!” after this correction.
- **CodeAssist Build result:** Passed (user-confirmed)
- **Exact commit tested:** FIX-003 code commit `c8c6280423074a732580aca7467f42de303a7dfa` (exact IDE HEAD not separately supplied)
- **Compose Live Preview:** Not confirmed; subsequent screenshot was supplied and prompted CHG-007.
- **Device/Emulator test:** Not confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** Inline timestamp appeared too vertically aligned with the final message line; refined in CHG-007.
- **Next task:** Pull and Build CHG-007, then compare inline-fit and overflow timestamp placement.



### Build #05 — WhatsApp-like inline timestamp vertical refinement (CHG-007)
- **Date:** 2026-12-03
- **Change ID(s):** CHG-007
- **Code commit message:** CHG-007 Lower inline timestamp for WhatsApp-like baseline
- **Code commit SHA:** `1949fb3e8e1717608595a81ee86369c36f3f5940`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Purpose / previous → new behavior:** Inline timestamp previously appeared almost on the same visual baseline as the final message line; it is shifted down 2dp to create the subtle WhatsApp-like lower placement while retaining balanced layout height.
- **Implementation summary:** Placement-only timestamp offset; message measurement, word wrapping and timestamp overflow behavior remain unchanged.
- **CodeAssist Build result:** Passed (user-confirmed: “Successfully Build Completed!” on 2026-12-03)
- **Exact commit tested:** CHG-007 source commit `1949fb3e8e1717608595a81ee86369c36f3f5940`; user confirmed Build after being instructed to Pull the latest source and Build. Exact IDE HEAD not separately supplied.
- **Compose Live Preview:** Not yet confirmed for the CHG-007 version; screenshot was supplied before this refinement.
- **Device/Emulator test:** Not confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** Visual position now compiles; final visual confirmation of the subtle baseline offset and bottom padding remains pending screenshot feedback.
- **Next task:** User to inspect Live Preview and send screenshot; refine only if visual mismatch remains.

**Count: 5/10 confirmed successful app builds.**



### Build #06 — Reference-matched incoming tail geometry (CHG-008 / FIX-004)
- **Date:** 2026-12-03
- **Change ID(s):** CHG-008, FIX-004
- **Code commit message:** CHG-008 / FIX-004 — match incoming tail to supplied SVG reference
- **Code commit SHA:** `cd1f169fcdec7df80558edbbeb44e90457931eea`
- **Changed source/config files:** `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`
- **Purpose / previous → new behavior:** Reconstructed the incoming bubble's top-left tail from the supplied 8×13 SVG path and corrected Bézier control-point direction while tracing the unified Compose outline.
- **Implementation summary:** Preserved the native Compose message/timestamp layout, adaptive width and customization. Tail defaults remain 8dp × 13dp with a 12dp body radius.
- **CodeAssist Build result:** Passed (user-confirmed after this source revision)
- **Exact commit tested:** `cd1f169fcdec7df80558edbbeb44e90457931eea`
- **Compose Live Preview:** Not separately confirmed
- **Device/Emulator test:** Not separately confirmed
- **Automated tests:** Not confirmed
- **Known limitations / related Bug IDs:** User reported the tail now looks correct; broader UI/UX experiments remain future work.
- **Next task:** Use Teddy-UI for the next isolated UI/UX experiment; port accepted changes to Teddy-WebApp under the shared Repository Strategy.

**Count: 6/10 confirmed successful app builds.**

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
