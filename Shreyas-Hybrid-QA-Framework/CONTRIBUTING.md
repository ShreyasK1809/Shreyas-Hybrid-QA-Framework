# Contributing to ZigWheels Hybrid QA Automation Framework

Thank you for your interest in contributing! Please follow these engineering and QA standards when submitting changes.

## Engineering Standards
- **Language & Stack:** Java 25, Selenium WebDriver, TestNG, Maven, Apache POI, Extent Reports, Log4j2.
- **Page Object Model (POM):** Keep all locators and UI interactions inside `src/main/java/com/zigwheels/pages/`. Test classes under `src/test/java/com/zigwheels/tests/` should only orchestrate flows and assertions.
- **Synchronization:** Use explicit waits (`WaitUtility` / `BasePage` visible-element helpers). Avoid `Thread.sleep()`.
- **Test Independence:** Every `@Test` method must run cleanly on its own via `BaseTest` (`@BeforeMethod` / `@AfterMethod`).
- **No Hardcoded Secrets:** Never commit passwords, tokens, or real user credentials. Use system properties or environment variables.

## Ethical Testing Policy
- Do **not** automate CAPTCHA bypass, OAuth/2FA login bypass, or mobile OTP submission.
- Do **not** submit live dealer lead forms or run JMeter load tests against production `zigwheels.com`.

## Pull Request Checklist
1. Run `mvn clean test-compile` and verify zero compilation errors.
2. Run Smoke suite (`mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml`) and inspect Extent Reports and Log4j2 logs.
3. Update relevant manual test cases (`test-documentation/`) if adding new modules.
4. Keep commits atomic with clear messages (e.g., `feat(search): add async suggestion wait`).
