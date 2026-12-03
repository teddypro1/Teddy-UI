# Teddy-UI — Testing & Verification Record

Build, Compose Preview, device execution এবং automated tests আলাদা verification layer। একটির ফল অন্যটি প্রমাণ করে না।

## Verification status at documentation baseline

| Layer | Status | Evidence |
|---|---|---|
| GitHub source commit | Passed | CHG-001 commits `5e16e9c` and `be947f5`; latest source fetched and inspected |
| CodeAssist Build | Passed (user-confirmed) for historical builds; CHG-007 Passed (user-confirmed Build #5) | Build #1: CHG-001; Build #2: CHG-002, exact tested HEAD `c301888575a136b0a476c7757291ddd4664e4ecc`. CHG-004 Build #3 confirmed by user; CHG-007 Build #5 confirmed successful by user |
| Compose Live Preview | Not confirmed | No user report |
| Emulator / physical device | Not confirmed | No user report |
| Automated tests | Not established | No test suite confirmed |
| Release/package install | Not established | No release record |

## Verification template

### Build
- Exact code commit tested:
- CodeAssist Build: Not Run / Pending User / Passed / Failed
- Date:
- Error/log (if failed):
- User confirmation/reference:

### Compose Live Preview
- Exact source commit:
- Preview function/screen:
- Result: Not Run / Pending User / Passed / Failed / Not Applicable
- Visual issue:

### Device / Emulator
- Device or emulator/API level (if provided):
- Exact commit:
- Launch result:
- Interaction scenarios:
- Screen size/orientation/accessibility observations:
- Result:

### Automated tests
- Test command/task:
- Test cases:
- Result/report:
- Exact commit:

## Attempt log

Initial documentation upgrade-এর সময় কোনো failed বা successful app verification attempt confirm করা হয়নি।

## Rules

1. Failed/pending attempts এখানে থাকবে; successful build current Build History-তেও summary হবে।
2. Build History-তে শুধু user-confirmed successful app build, code commit-এর সঙ্গে linked থাকবে।
3. Tested commit অজানা হলে uncertainty লিখুন।
4. Preview render APK build বা runtime behavior প্রমাণ করে না।
5. Verification method প্রযোজ্য না হলে Not Applicable ও কারণ লিখুন।


### CHG-005 — Timestamp final-line layout attempt
- **Source commit:** `cb79ee33c47b3c86418bca1842d0ae4528c9971b`
- **CodeAssist Pull:** Pending user
- **CodeAssist Build:** Pending User
- **Compose Live Preview:** Not Run / Not confirmed
- **Device / Emulator:** Not Run / Not confirmed
- **Scenarios to inspect after Build:**
  1. Short one-line message where timestamp fits beside the final line.
  2. Multi-line message where timestamp fits after the final word.
  3. Multi-line message where some horizontal space remains but is insufficient for the complete timestamp; timestamp should move below while the final message word stays on its original line.
  4. Confirm the additional timestamp line increases bubble height and remains right-aligned.
- **Expected constraint:** Timestamp placement must not change message word wrapping.


### CHG-006 — Timestamp alignment / measurement correction
- **Source commit:** `508ab9ed4c1ecc2ae4b34ec025b3c21967ff3fa8`
- **CodeAssist Pull:** Pending user
- **CodeAssist Build:** Pending User
- **Compose Live Preview:** Not Run / not confirmed
- **Device / Emulator:** Not Run / not confirmed
- **Scenarios to inspect after Build:**
  1. Short one-line message: bubble grows to include timestamp; timestamp right edge aligns with bubble content right edge.
  2. Multi-line message whose last line has enough room: timestamp is right-aligned on that final line.
  3. Multi-line message with insufficient room: final message word remains in place; timestamp alone moves to an additional right-aligned line.
  4. Resize parent width while keeping same message; timestamp position updates using current text geometry.
  5. Explicit newline in demo message remains a multi-line test.
- **Expected constraint:** Timestamp must not reserve width that changes message word wrapping.


### FIX-002 — Compile error retest
- **Code commit:** `3284597833638e723cd260b8877c3dc1283174d6`
- **Correction:** SubcomposeLayout imported from `androidx.compose.ui.layout`; invalid top-level roundToPx import removed.
- **CodeAssist Pull:** Pending user
- **CodeAssist Build:** Pending user
- **Expected:** The unresolved receiver and cascading measurement errors should clear once SubcomposeLayout resolves. Any remaining independent diagnostics must be reviewed from the next Build output.


### FIX-003 — Custom layout constraints compile correction
- **Code commit:** `c8c6280423074a732580aca7467f42de303a7dfa`
- **Correction:** Replaced unavailable `constrainWidth/constrainHeight` calls with min/max range clamping via `coerceIn`.
- **CodeAssist Pull:** Pending user
- **CodeAssist Build:** Pending user
- **Expected:** The two reported unresolved references should be resolved. Any new diagnostics should be reviewed separately.


### CHG-007 — Inline timestamp vertical refinement
- **Source commit:** `1949fb3e8e1717608595a81ee86369c36f3f5940`
- **Change:** Inline timestamp is shifted down by 2dp relative to the final message line; custom layout height grows accordingly to retain bottom padding. Message wrapping is not changed.
- **CodeAssist Pull:** User was instructed to Pull before Build; Pull completion not separately reported
- **CodeAssist Build:** Passed (user-confirmed on 2026-12-03; Build #5)
- **Compose Live Preview:** Updated screenshot pending
- **Device / Emulator:** Not confirmed
- **Scenarios:**
  1. Short one-line message with inline timestamp: timestamp should appear subtly lower, not on the same visual baseline.
  2. Multi-line message with timestamp fitting on the final line: same subtle lower offset.
  3. Timestamp overflow: timestamp remains on its own right-aligned row; message final word must not move.
  4. Compare lower timestamp edge and bubble bottom padding; ensure no clipping.


## CHG-008 — Incoming tail SVG geometry (pending verification)
- **Code commit:** `cd1f169fcdec7df80558edbbeb44e90457931eea`
- **Change:** Replaced the approximate top-left tail curve with the supplied HTML reference's 8×13 SVG path, including its original cubic Bézier control points. Defaults are now tail 8dp × 13dp and corner radius 12dp.
- **CodeAssist Pull:** Pending user confirmation
- **CodeAssist Build:** Pending user confirmation
- **Compose Live Preview:** Pending
- **Device / Emulator:** Not confirmed
- **Scenarios:**
  1. Compare tail outline and curve against the supplied HTML reference at 1× visual scale.
  2. Confirm tail joins the body without a seam or transparent gap.
  3. Confirm the top-left body corner is square and the tail remains visible.
  4. Confirm Light/Dark colors, responsive width and existing timestamp placement are unchanged.
  5. If custom tail dimensions are used, confirm the scaled curve remains smooth.

- **FIX-004 correction:** The SVG-derived cubic segment's control-point order was reversed to match the source curve while tracing it backward. Latest code commit: `cd1f169fcdec7df80558edbbeb44e90457931eea`; rerun the same tail-shape Build/Preview checks.


## CHG-009 — Interactive Chat List & Tick State Lab (pending verification)
- **Code commits:** `2552ac9526282d75e39691b9d625e5cc641261cd`; `c98932a9af07d824fbad651d7930805261cc2a1a`
- **CodeAssist Pull:** Pending user
- **CodeAssist Build:** Pending user
- **Compose Live Preview:** Not Run / pending user
- **Device / Emulator:** Not Run / pending user
- **Automated tests:** Not added
- **Scenarios after Build:**
  1. Tap a row repeatedly and confirm Sent → Delivered → Read → Unread cycle.
  2. Use direct state chips to render Pending clock, single grey tick, double grey tick and double blue tick.
  3. Select Unread 1: badge must be a centered 20dp circle; select Unread 12: badge must widen into a pill and keep the number centered.
  4. Confirm unread timestamp changes to green and returns to grey when state is read/sent/delivered.
  5. Search by contact name and preview text; clear query and restore all rows.
  6. Toggle Light/Dark and inspect neutral tick colors and text contrast.
  7. Toggle Layout Bounds and confirm outlines surround avatar, tick and timestamp without changing layout dimensions.
  8. Confirm avatar remains 48dp and outgoing preview has no “You:” prefix.
  9. Tap each bottom tab and confirm the selected pill and title change.
- **Known scope limit:** Prototype state is local only. It does not validate production unread receipt updates or backend behavior.
- **Status:** Implemented-Unverified; do not mark Passed until user supplies Build and visual/interaction results.
