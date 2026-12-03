# Test approach

## Objective
Validate the critical customer journey from sign-in through product selection and checkout, while checking access control and key validation behaviour. Testing is risk-based: prioritise failures that block customers, corrupt cart/order state, or produce an incorrect payable amount.

## Scope

**In scope:** login, inventory visibility, product sorting, cart state, checkout form validation, order summary arithmetic, order completion, and logout/session behaviour as a documented manual scenario.

**Out of scope:** payment gateway integration (the demo does not represent a real payment), API/database testing, security penetration testing, accessibility audit, performance/load testing, mobile layout and broad cross-browser certification.

## Test levels and approach

- Smoke: application reachable; valid login; inventory visible.
- Functional E2E: add/remove product, cart contents, sorting, checkout validation and order confirmation.
- Negative: invalid credentials, locked account, missing required checkout information.
- Regression: rerun the critical suite after application or framework changes.

## Risk prioritisation

| Priority | Risk | Coverage |
|---|---|---|
| P0 | Legitimate users cannot sign in / locked users gain access | Valid and locked-out login |
| P1 | Cart contents differ from customer selection | Add/remove and cart membership |
| P1 | Customer is charged an incorrect amount | Subtotal + tax = total; order confirmation |
| P1 | Checkout accepts incomplete mandatory data | Missing first-name validation |
| P2 | Product discovery ordering is incorrect | Price ascending sort |
| P2 | Session remains accessible after logout | Documented manual scenario |

## Framework design

Java 17 + Selenium 4 + TestNG + Maven + Allure. Page Object Model separates page locators/actions from scenario intent. `BaseTest` owns browser lifecycle; each test gets a clean session. Explicit waits target observable state, and assertions verify user-visible outcomes. Tests are sequential to avoid contention against the shared public demo site.

## Execution and evidence

Run `mvn clean test`. Maven Surefire produces machine-readable XML and text summaries in `target/surefire-reports`. Allure TestNG produces raw result files in `target/allure-results`; render with `allure serve target/allure-results`. Preserve the report output, browser version, execution timestamp and commit SHA when submitting evidence. Do not label unexecuted tests as passed.

## Exit criteria

- All P0/P1 automated scenarios pass, or each failure is triaged with reproducible evidence.
- No unexplained failures; environment failures are separated from product defects.
- Test report and run metadata are attached to the submission.
