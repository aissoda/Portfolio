# Administrate development roadmap

**Resume at M1.6 and M1.7.** Establish a repeatable way to provision the first development administrator, then prove that login, dashboard refresh and logout work with the same session. Finish M1 before starting the PayNet simulator.

Reviewed 30 December 2026 on `master` at `2db798d`, including local edits and untracked files. This was a source review only. No application run, test run or database inspection was performed. A fresh checkout of that commit alone will lack some of the work described here.

## How to continue as lead developer

- The owner implements changes. Stay **read-only** by default. Review source, explain trade-offs and provide focused snippets with file paths and acceptance checks. Do not edit files, run builds or tests, start services, change the database or commit changes. The owner's request to create this document applies only to its initial creation.
- Start each session by reading this file, checking the current branch and local changes, and inspecting the relevant source and tests. Include untracked work. Reconcile differences with the owner’s latest instructions. Never assume an earlier snapshot is still current.
- Work through one open task at a time. Report what changed, what remains unverified and the next concrete step. For verification, review existing reports or results the owner shares. Propose roadmap updates in chat unless the owner requests a file update.
- Keep all credentials out of examples, logs and handoffs. Use environment variable names only. PayNet Malaysia is the only payment network in scope. All payment behavior in this roadmap is simulated locally.

## Current position

| Milestone | Assessment | Evidence still needed |
| --- | --- | --- |
| M1 · Session login | In progress. Account lookup, login, logout, last-login recording and sidebar wiring exist. | Repeatable first login, session lifecycle, credential erasure, access rules and passing integration tests. |
| M2 · PayNet dummy payments | Planned. The [sidebar](../frontend/src/config/sidebarNavigation.ts) links to `/payment` only. | No payment route, migration, service, simulator, history or tests found. |

**Status key.** Implemented means source exists. Partial means a specific gap remains. Unverified means the behavior still needs evidence. Planned means work has yet to start. Reserve verified for a check with a recorded result and date.

### Project map

- [Maven configuration](../pom.xml) declares Java 25, Spring Boot 4.1.2 and Spring Modulith 2.2.0. Keep the modular monolith, Spring Security HTTP sessions, Spring Data JPA and Flyway. [Compose](../compose.yaml) uses PostgreSQL 17.
- [Java source](../src/main/java/com/arhnstech/administrate/) contains `identity` and `web`. [Thymeleaf templates](../src/main/resources/templates/) render pages and mount [React components](../frontend/src/) built with TypeScript and Vite. Treat `src/main/resources/static/app/` as generated output.
- [Tests](../src/test/java/com/arhnstech/administrate/) cover normalization, account creation, duplicate emails and module boundaries. PostgreSQL Testcontainers support exists. No session integration test was found.
- The generated-password advice in the README and runbook predates the current security configuration. [Scaffolding](decision/scaffolding.md) describes proposed modules. Check actual files and [migration versions](../src/main/resources/db/migration/) before planning changes.

## M1 · Session login

| ID | Status | Source and remaining work |
| --- | --- | --- |
| M1.1 | Implemented | `UserAccount` and `V1__create_users_table.sql` define UUIDs, unique email, password hash, role, status, timestamps and version. |
| M1.2 | Implemented | `UserRepository` and `UserAccountService.createAccount` normalize email, check duplicates and encode passwords. |
| M1.3 | Implemented | `DatabaseUserDetailsService` loads by email. `UserPrincipal` supplies authorities and account status. Verify active, inactive and disabled cases. |
| M1.4 | Implemented | [IdConfiguration](../src/main/java/com/arhnstech/administrate/identity/IdConfiguration.java) configures form login and sessions as needed. [Login form](../src/main/resources/templates/auth/login.html) posts email as `username`, plus password and CSRF token. |
| M1.5 | Implemented | `UserUtil.normalizeEmail` now uses `isBlank()`. Review results for `IdentityModuleTest.rejectBlankEmail` when available. |
| M1.6 | Partial | [Temporary initializer](../src/main/java/com/arhnstech/administrate/identity/initializeAccountTemp.java) is entirely commented out. Development properties map admin credentials, but no active first-account path was found. Existing database contents are unknown. |
| M1.7 | Unverified | Login targets `/dashboard`. Sidebar posts to `/logout` with CSRF. Security clears authentication, invalidates the session and deletes `JSESSIONID`. Verify the full sequence below. |
| M1.8 | Implemented | `UserEventListener` handles `AuthenticationSuccessEvent` and calls transactional `loginSuccess` → `recordLogin`. Confirm the timestamp persists after reloading the account. |
| M1.9 | Partial | [Base layout](../src/main/resources/templates/layout/base.html) passes the authenticated email through [sidebar entry](../frontend/src/entries/sidebar.tsx) to `UserProfile`. Both name and email use the same value. Show email once unless a display name is available. Check two accounts. |
| M1.10 | Partial | A 30-minute timeout, HttpOnly and SameSite=Lax are configured. `UserPrincipal` retains a final password hash. Support credential erasure and verify that the session principal no longer carries the hash. |
| M1.11 | Planned | ADMIN and USER authorities exist. Protected routes currently require authentication only. Confirm which actions are admin-only and enforce those rules server-side. |
| M1.12 | Planned | Add authentication integration coverage using Spring Boot, MockMvc, Spring Security test support and PostgreSQL Testcontainers. |

### Next guidance for the owner

1. **M1.6 — First administrator.** Check whether the temporary initializer was deliberately retired after local setup. Preserve any existing user. For repeatable fresh setup, recommend an explicitly enabled, dev-only `ApplicationRunner` or document an existing provisioning method. Bind `app.admin.email` and `app.admin.password` from `ADMIN_EMAIL` and `ADMIN_PASSWORD`. Reject blank values, normalize the email and call `createAccount(..., Role.ADMIN)` only when absent. Never reset a password or promote an existing user on startup. Verify a second start creates no duplicate and non-dev startup creates no administrator.
2. **Configuration hygiene.** The current working copy has a literal datasource password in `application.properties`. Recommend externalizing it before sharing changes. Inspect the disabled initializer for literal credentials before reusing or committing it.
3. **M1.7 and M1.12 — Prove the flow.** Suggest a `SessionLoginIntegrationTest` alongside the existing tests. Create an isolated active user through the account service in the test database. Submit the real login form through the security filter chain. Reuse the returned session on two dashboard requests and logout. A mocked authenticated user alone would skip password verification.
4. **M1.8–M1.11 — Close remaining gaps.** Verify persisted login time and sidebar identity, finish credential erasure and agree on the role policy. Review the owner's test results before marking M1 complete.

### M1 acceptance checks

- [ ] A clean development setup provisions the first admin once. A valid database login redirects to `/dashboard`. Refresh keeps the same identity.
- [ ] Anonymous dashboard access redirects to login. Wrong passwords, unknown emails, inactive and disabled accounts yield a generic failure and no authenticated session.
- [ ] Only successful authentication advances `last_login_date`. The dashboard and sidebar identify the same user. The session principal has no password hash.
- [ ] Missing or invalid CSRF tokens are rejected on protected POSTs. Valid logout redirects to `/login?logout`. The old session cannot reopen the dashboard.
- [ ] Idle expiry requires login again. Verify actual timeout behavior in a running servlet container. Test both allowed and denied role cases.
- [ ] The owner reports passing identity and session tests. Record the tested revision, results and any remaining exceptions.

## M2 · PayNet dummy payments

**Scope.** Build a local checkout simulator, transaction history and simulated status notifications. DuitNow Online Banking/Wallets is the proposed one-time checkout flow. Confirm that choice and payment ownership before finalizing the schema. No live calls, bank credentials, real transfers, other providers, company registration or production credentials belong in M2.

**Ownership decision.** If the signed-in account is the payer, use its authenticated ID. If Administrate manages payments for external applications, distinguish the operator, application and external customer. Define who can create, view and simulate a payment before choosing foreign keys.

### Proposed design

Keep business rules in a new `payments` module. The controller calls `PaymentService`, which owns persistence and state transitions. A `paynet` package contains the gateway and local simulator. Internal payment events provide a history of decisions. The following contract is an application design proposal, independent of the eventual merchant API.

```java
public interface PayNetGateway {
    PayNetCheckout initiatePayment(UUID paymentId, long amountInSen, String reference);
    PayNetPaymentResult checkStatus(String checkoutId);
}

public record PayNetCheckout(String checkoutId, String redirectUrl, PaymentStatus status) {}
```

Use integer sen for MYR. RM 49.90 is 4990 sen. Reserve the next unused Flyway version, currently `V2__create_payments_table.sql`. Proposed fields include a UUID, owner reference, unique merchant reference, unique checkout ID, provider reference, positive `amount_sen`, currency, status, simulation flag, scoped idempotency key, creation and modification times, nullable paid time and optimistic version. Use timezone-aware timestamps.

```text
CREATED → PENDING → SUCCESS | FAILED | CANCELLED | EXPIRED
```

A delayed result stays pending until confirmed or expired. A browser return displays the stored status. Only a server-side check against the simulator can confirm success. Verify checkout identity, reference, amount and currency. Repeated or late events must preserve a final outcome and its original paid time.

### Delivery checklist

| ID | Planned work | Acceptance condition |
| --- | --- | --- |
| M2.1 | Payment domain and migration | Ownership is agreed. Schema enforces money and uniqueness constraints. |
| M2.2 | Repository and service | Persist and reload payments. Reject invalid transitions. |
| M2.3 | PayNet gateway | Define checkout and status results with enough data to reconcile a payment. |
| M2.4 | Dummy gateway and checkout store | Explicit local development mode produces simulated IDs and local redirects. No external network calls. |
| M2.5 | Payment creation | Authenticated, CSRF-protected creation validates ownership and uses a server-validated amount. |
| M2.6 | Simulated checkout | Clearly label the simulator. Offer dummy bank selection, approval, rejection, cancellation, delay and expiry. |
| M2.7 | Status and notifications | Simulate notifications and status enquiry. Handle missing, repeated and out-of-order results. |
| M2.8 | Dashboard and history | Wire `/payment` to authorized transaction history and details. Label simulated records clearly. |
| M2.9 | Duplicate prevention | Repeating an identical request returns the same payment. Reject conflicting reuse of a key. Test concurrent requests. |
| M2.10 | Access and integrity | Deny unauthorized access, forged success redirects and mismatched results. Restrict simulation controls to development. |
| M2.11 | Tests | Exercise all outcomes, retries, authorization and persistence. Verify the simulator is unavailable outside its intended environment. |
| M2.12 | Future integration notes | Document company onboarding decisions, credential handling, callback verification, reconciliation and testing still required for live use. |

**M2 is complete** when the owner can demonstrate the full local flow from creation through confirmed history, tests cover the outcomes and failure cases above, and no real money or bank data is involved. Live integration remains a separate future project. Recheck the company's onboarding route and technical contract before designing a live adapter.

Reference material from the original plan includes [PayNet merchant onboarding](https://knowledgebase.paynet.my/hc/en-us/articles/60510480029849-How-can-I-start-enabling-DuitNow-Pay), [DuitNow Online Banking/Wallets](https://paynet.my/business-solutions/duitnow-online-banking-wallet.html) and [one-time payment flows](https://docs.developer.paynet.my/docs/duitnow-pay/integration/paynet-hosted-page/payment-intent).

## Handoff format

End each review with the date and revision, task IDs reviewed, evidence observed, checks still pending and the next action for the owner. Keep proposed designs distinct from implemented behavior. If the working tree differs from this snapshot, lead with those differences.
