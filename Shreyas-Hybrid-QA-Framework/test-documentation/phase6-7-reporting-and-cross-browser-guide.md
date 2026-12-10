# Phases 6 & 7: Reporting, Logging & Cross-Browser Testing Guide

## 1. Reporting & Logging Architecture (Phase 6)

### Extent Reports (`ExtentReportManager.java` + `TestListener.java`)
- **Output Path:** `reports/ExtentReport_<yyyyMMdd_HHmmss>.html`
- **Thread Safety:** Uses `ThreadLocal<ExtentTest>` so parallel TestNG suites (`cross-browser.xml`) log steps, pass/fail outcomes, and failure screenshots to the exact right test entry without cross-thread contamination.
- **Automatic Failure Evidence:** On `ITestListener.onTestFailure`, `ScreenshotUtility.captureScreenshot(...)` saves a timestamped `.png` under `screenshots/` and attaches it directly to the failed Extent Report node.
- **Verified Sandbox Output:** `reports/ExtentReport_20261210_200520.html` recorded all 23 regression invocations (`22` passed, `1` failed with attached screenshot for `LoginModalTest`).

### Log4j2 Logging (`src/main/resources/log4j2.xml`)
- **Appenders:** Console appender + RollingFile appender (`reports/logs/automation.log`, rolling daily or at `10 MB`, retaining up to `10` archived logs).
- **Format:** Timestamp, thread name, log level (`INFO` / `WARN` / `ERROR`), logger class, and structured message.
- **Verified Sandbox Output:** `reports/logs/automation.log` (`93 KB`) captured full WebDriver lifecycle, page navigation URLs, extracted listings/prices, assertion failures, and screenshot paths.

---

## 2. Cross-Browser Testing Strategy (Phase 7)

### Thread-Safe Multi-Browser Support
`DriverFactory` stores each session in `ThreadLocal<WebDriver>`, and `WebDriverFactory` supports:
- **Google Chrome / Chromium** (`-Dbrowser=chrome`) — via `ChromeOptions` (`--headless=new`, `--disable-notifications`, `--window-size=1920,1080`)
- **Mozilla Firefox** (`-Dbrowser=firefox`) — via `FirefoxOptions` + `FirefoxProfile` (web notifications and push disabled)
- **Microsoft Edge** (`-Dbrowser=edge`) — via `EdgeOptions` (`--headless=new`, `--disable-notifications`)

### Execution Commands
```bash
# Single browser override
mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml -Dbrowser=chrome -Dheadless=true
mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml -Dbrowser=firefox -Dheadless=true
mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml -Dbrowser=edge -Dheadless=true

# Parallel Cross-Browser Smoke Suite (Chrome + Firefox + Edge)
mvn test -DsuiteXmlFile=src/test/resources/suites/cross-browser.xml
```

### Browser Compatibility Matrix (Honest Verification Status)
| Browser | Framework Support | Sandbox VM Status | Notes |
| :--- | :--- | :--- | :--- |
| **Google Chrome / Chromium** | Implemented (`ChromeOptions`) | **VERIFIED** (`22/23 PASS`, `1 FAIL`) | Executed live on Chromium `156.0.8078.114` |
| **Mozilla Firefox** | Implemented (`FirefoxOptions`) | **NOT TESTED** | Firefox binary not installed in sandbox VM; configured for local & CI |
| **Microsoft Edge** | Implemented (`EdgeOptions`) | **NOT TESTED** | Edge binary not installed in sandbox VM; configured for local & CI |

---

## 3. Desktop Browser Emulation vs. Real Mobile Device Testing

A key QA architecture distinction interviewers frequently test:

| Dimension | Desktop Browser Emulation (Chrome DevTools / Viewport Resize) | Real Mobile Device Testing (Appium / BrowserStack / Physical Devices) |
| :--- | :--- | :--- |
| **What It Verifies** | CSS media queries, responsive layout breakpoints, mobile navigation drawers, DOM visibility | True touch gestures, mobile Safari (WebKit) / Chrome Android rendering, hardware keyboard, GPS/network throttling, battery/memory constraints |
| **Limitations** | Still runs desktop Blink/V8 engine; does not reproduce iOS WebKit quirks, native share sheets, or real touch-scroll physics | Higher infrastructure cost and slower execution than headless desktop runs |
| **How This Framework Uses It** | Supports desktop viewport verification via Selenium WebDriver | Out of scope for pure Selenium desktop runs; recommended as a dedicated Appium / cloud device-farm layer for production mobile sign-off |
