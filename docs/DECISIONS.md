# Teddy-UI — Decision Log

স্থায়ী প্রভাব ফেলে এমন product/technical decision এখানে থাকবে। পুরোনো rationale জানা না থাকলে “not recorded” লিখুন; পরে বানিয়ে rationale যোগ করবেন না।

## Existing project constraints (observed; historical rationale not recorded)

### ADR-001 — Kotlin as app language
- **Status:** Accepted / existing baseline
- **Decision:** Android app source Kotlin-এ।
- **Evidence:** Current MainActivity ও module configuration.
- **Rationale:** Historical rationale not recorded.

### ADR-002 — Jetpack Compose for UI
- **Status:** Accepted / existing baseline
- **Decision:** UI Jetpack Compose-এ।
- **Evidence:** MainActivity uses setContent and composables.
- **Rationale:** Historical rationale not recorded.

### ADR-003 — Material 3 UI components
- **Status:** Accepted / existing baseline
- **Decision:** Material 3 project UI stack-এর অংশ।
- **Evidence:** Existing source/project setup.
- **Rationale:** Historical rationale not recorded.

### ADR-004 — Main working branch is main
- **Status:** Accepted / workflow constraint
- **Decision:** User permission ছাড়া কাজ main branch-এ হবে।
- **Evidence:** Established project workflow.
- **Rationale:** Single-branch CodeAssist/GitHub workflow maintain করা।

## Decision entry template

### ADR-XXX — Decision title
- **Date:**
- **Status:** Proposed / Accepted / Superseded / Rejected
- **Context/problem:**
- **Decision:**
- **Alternatives considered:**
- **Why chosen:**
- **Consequences/trade-offs:**
- **Related Change/Feature IDs:**
- **Review trigger:**

Significant architecture, storage, security, navigation, networking, dependency and data migration choices এখানে record করুন।
