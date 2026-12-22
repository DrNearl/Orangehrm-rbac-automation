# orangehrm-rbac-automation

Portfolio framework for Selenium 4, Java 17, Maven and TestNG against the public OrangeHRM demo. Browser sessions are isolated per TestNG worker, configuration supports JVM/environment overrides, and failed tests attach PNG evidence to Allure and save it under `target/screenshots`.

## Architecture

- `config/ConfigReader` resolves system properties, environment variables and `config.properties`.
- `driver/DriverFactory` creates thread-local Chrome or Edge sessions with Selenium Manager.
- `pages/` contains page objects and reusable explicit wait helpers for Vue controls.
- `utils/` creates unique test identities and stores screenshot evidence.
- `src/test/` contains lifecycle, listener, scenario tests and TestNG suite configuration.

## Prerequisites and runs

Install Java 17, Maven, and Chrome or Edge. Selenium Manager resolves the matching driver automatically.

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
mvn clean test -Dbrowser=edge -Dheadless=false
mvn clean test -Dgroups=Smoke
```

Generate and view the Allure report after a test run:

```bash
mvn allure:report
```

CI workflow: [OrangeHRM authentication checks](https://github.com/DrNearl/Orangehrm-rbac-automation/actions/workflows/maven-tests.yml). The CI job runs login, invalid-credential, and logout protection checks. PIM, RBAC provisioning, and leave workflows remain in the full suite because they depend on mutable shared demo data.

## Interview talking points

1. Vue dropdowns and result tables are custom elements, so page objects wait for their visible options and parse `.oxd-table-card` rows instead of relying on native select controls.
2. Generated employee IDs and usernames isolate new records on a shared demo tenant; tests avoid changing the built-in administrator and existing employees.
3. `ThreadLocal<WebDriver>` keeps parallel class executions on separate browser sessions and removes each session after its test.

The demo tenant is shared and can change independently. Run only against the configured public demo or an explicitly authorized OrangeHRM test environment.
