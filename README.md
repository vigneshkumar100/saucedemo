# Sauce Demo – End-to-end automation assessment

A risk-based UI automation sample for [Swag Labs / Sauce Demo](https://www.saucedemo.com/) using Java 17, Selenium 4, TestNG, Maven and Allure. The framework uses Page Object Model and Selenium Manager (no manually downloaded ChromeDriver).

## Prerequisites

- Java JDK 17+
- Maven 3.8+
- Google Chrome (current stable)
- Internet access on first run to resolve Maven dependencies and Selenium Manager's matching driver

## Run

```bash
mvn clean test
```

Headless execution:

```bash
mvn clean test -Dheadless=true
```

Override URL / credentials if required:

```bash
mvn clean test -DbaseUrl=https://www.saucedemo.com/ -Dusername=standard_user -Dpassword=secret_sauce
```

TestNG XML suite: `testng.xml`. Surefire XML/text results are written under `target/surefire-reports/`; Allure raw results are written under `target/allure-results/`.

Generate and view the Allure report (requires the free Allure command-line tool installed locally):

```bash
allure serve target/allure-results
```

Do not commit `target/` or generated browser artifacts. The repository includes no credentials other than Sauce Demo's publicly documented demo credentials; pass overrides via system properties or CI secrets.

## Project structure

```text
src/test/java/com/saucedemo/
  base/BaseTest.java              # browser lifecycle and shared configuration
  pages/                          # page objects and user-facing page operations
  tests/                          # focused end-to-end test classes
pom.xml                           # dependencies and build
 testng.xml                       # suite selection
 docs/                            # test approach and scenario catalogue
```

## Design decisions

- Page Object Model keeps selectors and page actions out of test intent.
- Explicit waits are used for state transitions; implicit wait is disabled to avoid mixed-wait behaviour.
- Each test receives a fresh browser session, improving isolation and reducing order dependency.
- Selenium Manager resolves the browser driver, reducing local setup and driver-version drift.
- Tests assert business outcomes (access granted/denied, cart membership, sorted price, checkout validation, order confirmation and arithmetic), not only clicks.
- The default suite is sequential. Parallel execution is intentionally not enabled against a shared public demo environment.

## Assumptions and limitations

- This is a public demonstration storefront, not a production system. Data, availability and behaviour may change without notice.
- The default account is `standard_user` / `secret_sauce`; `locked_out_user` is used for the lockout scenario. These are demo credentials, not private secrets.
- Tests are UI-level and depend on the live site and Chrome. Network outages, bot protection or upstream changes can cause environmental failures.
- Coverage is deliberately selective for a six-hour exercise. API, database, accessibility, security penetration, cross-browser, mobile and load testing are outside scope.
- The price-sort check uses the known demo catalogue's lowest price ($7.99); a catalogue change requires updating the expected value or asserting a general ordering invariant.
- No execution result is claimed in this repository until the suite is run in the recipient's environment. Use the generated Surefire and Allure outputs as the execution report. Record the date, browser version and pass/fail counts when running it.

## Risk-based automation selection

Automated first: authentication (including access denial), cart add/remove, price sorting, mandatory checkout validation, and successful checkout with amount reconciliation. These cover the highest-value user journey and common failure points with deterministic assertions. Less frequent or lower-return cases are documented but left manual to keep the suite focused and stable.

See [`docs/test-approach.md`](docs/test-approach.md) and [`docs/test-scenarios.md`](docs/test-scenarios.md).
