# Teddy-UI — Bug Tracker

প্রতিটি reproducible defect-এর স্থায়ী Bug ID থাকবে। Feature request বা unfinished work Bug নয়—সেগুলো Feature Registry/next task-এ থাকবে।

## Bug inventory

Inspected source/project context থেকে কোনো confirmed defect report পাওয়া যায়নি। এটি “কোনো bug নেই” নিশ্চয়তা নয়; শুধু এখনো documented/confirmed Bug নেই।

## Bug status

Open / Investigating / Fixed-Unverified / Verified / Won't Fix

## Bug entry template

### BUG-XXX — Short title
- **Status:**
- **First observed date:**
- **Affected version/commit:**
- **Affected Feature ID:**
- **Severity / impact:**
- **Environment:** CodeAssist / Android version / device (known details only)
- **Steps to reproduce:**
- **Expected result:**
- **Actual result:**
- **Error/log:**
- **Suspected cause:**
- **Fix and changed files:**
- **Fix commit SHA:**
- **Retest evidence / exact commit:**
- **Regression checks:**
- **Notes:**

Reproduction steps invent করবেন না এবং relevant retest ছাড়া bug fixed বলবেন না।


### BUG-001 — Timestamp was not right-aligned and layout geometry could become stale
- **Status:** Fixed-Unverified
- **First observed date:** 2026-12-01 (found during source/commit review)
- **Affected version/commit:** CHG-005, `cb79ee33c47b3c86418bca1842d0ae4528c9971b`
- **Affected Feature ID:** FEAT-003
- **Severity / impact:** UI correctness; timestamp could appear directly after the final glyph rather than at the bubble content's right edge, and remembered text geometry could be stale after parent width changes.
- **Environment:** GitHub source review; no device failure report supplied.
- **Steps to reproduce:** Not confirmed on device. Inspect CHG-005 placement logic and change parent width without changing message text.
- **Expected result:** Timestamp's right edge aligns with the bubble content's right edge; current final-line geometry is used after width changes.
- **Actual result:** Timestamp x-position was calculated as final-line-right plus gap; TextLayoutResult was retained in remembered state keyed only by message.
- **Suspected cause:** Placement based on the final glyph edge instead of content right edge, plus state-held layout result.
- **Fix and changed files:** Replaced state-backed Layout with SubcomposeLayout, capture current TextLayoutResult in the measure pass, align timestamp to content right edge, allow single-line bubble to grow for metadata, restore multiline demo test. File: `app/src/main/kotlin/com/teddy/ui/design/IncomingMessageBubble.kt`.
- **Fix commit SHA:** `508ab9ed4c1ecc2ae4b34ec025b3c21967ff3fa8`.
- **Retest evidence / exact commit:** Pending user Pull and Build; device retest not confirmed.
- **Regression checks:** Single-line, multi-line fit, multi-line overflow, width resize, explicit newline, font scaling and RTL.
- **Notes:** Fixed-Unverified until CodeAssist Build and visual/device review are confirmed.


### BUG-002 — Incorrect SubcomposeLayout and roundToPx imports
- **Status:** Fix committed; Build unverified
- **Date:** 2026-12-01
- **Affected commit:** CHG-006 `508ab9ed4c1ecc2ae4b34ec025b3c21967ff3fa8`
- **Symptom:** CodeAssist reported unresolved `SubcomposeLayout` and `roundToPx`; related measure-scope, constraints and subcompose errors cascaded from the unresolved layout import.
- **Root cause:** SubcomposeLayout was imported from the Foundation layout package instead of `androidx.compose.ui.layout`; roundToPx was imported as a top-level function though it is available as a Density receiver extension.
- **Fix:** Corrected the SubcomposeLayout package and removed the invalid roundToPx import.
- **Fix commit:** `3284597833638e723cd260b8877c3dc1283174d6`.
- **Retest:** Pull FIX-002 and Build. Confirm whether any independent compiler errors remain.


### BUG-003 — Unsupported Constraints constrainWidth/constrainHeight calls
- **Status:** Fix committed; Build unverified
- **Date:** 2026-12-01
- **Affected source:** CHG-006 custom SubcomposeLayout
- **Symptom:** CodeAssist reported unresolved references for `constraints.constrainWidth(contentWidth)` and `constraints.constrainHeight(contentHeight)`.
- **Root cause:** The Compose Constraints API available to this project does not expose those methods in this compilation context.
- **Fix:** Clamp the calculated dimensions with `coerceIn(constraints.minWidth, constraints.maxWidth)` and `coerceIn(constraints.minHeight, constraints.maxHeight)`.
- **Fix commit:** `c8c6280423074a732580aca7467f42de303a7dfa`.
- **Retest:** Pull FIX-003 and Build; inspect any remaining independent diagnostics.
