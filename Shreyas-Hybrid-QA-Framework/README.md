# Shreyas Hybrid QA Framework (ZigWheels)

An industry-standard, modular **Hybrid QA Automation Framework** built with **Java 25, Selenium WebDriver, TestNG, Maven, Apache POI, Extent Reports, and Log4j2** to validate core public user journeys on [ZigWheels](https://www.zigwheels.com/), complemented by manual QA documentation (Test Plan, Excel Test Cases, RTM), Postman API health/contract collections, MySQL/JDBC mock database validation, Apache JMeter load test plans, VS Code workspace configuration, and GitHub Actions CI/CD pipelines.

---

## Technology Stack

| Layer | Technology |
| :--- | :--- |
| Programming Language | Java 25 (Eclipse Temurin) |
| UI Automation | Selenium WebDriver `4.27.0` |
| Test Runner & Assertions | TestNG `7.10.2` |
| Build & Dependency Management | Apache Maven `3.9.9` |
| Design Pattern | Page Object Model (POM) + Hybrid Architecture |
| Data-Driven Testing | Apache POI `5.3.0` (`.xlsx`) + TestNG `@DataProvider` |
| Reporting | Extent Reports `5.1.2` (Thread-Safe HTML + Failure Screenshots) |
| Logging | Log4j2 `2.24.3` (Console + Rolling File Appender) |
| API Testing | Postman Collection v2.1 + Environment JSON (Newman CLI ready) |
| Database Testing | SQL, MySQL (`mysql-connector-j 9.1.0`), JDBC (Local Mock DB) |
| Performance Testing | Apache JMeter `5.6.3` (Authorized Local/Staging Only) |
| IDE & CI/CD | VS Code (`.vscode/` pre-configured), IntelliJ, Eclipse, Git, GitHub Actions |

---

## Real-Time Proof of Work (Execution Evidence)

All UI tests were compiled on **Java 21** and executed live against `https://www.zigwheels.com/` in headless Chromium `156.0.8078.114` (**22 Passed, 1 Failed, 0 Skipped** in `3m 34s`).

- **Archived Extent HTML Report:** [`docs/reports/ExtentReport_20261210_200520.html`](docs/reports/ExtentReport_20261210_200520.html)

### 1. Live Homepage Navigation & Search Capture
![ZigWheels Live Homepage Execution](docs/screenshots/live-zigwheels-homepage.png)

### 2. Live Vehicle Detail Page Verification (Tata Punch)
![Tata Punch Detail Page Verification](docs/screenshots/live-tata-punch-detail.png)

### 3. Automated Failure Screenshot Capture (`TestListener` + `ScreenshotUtility`)
When `LoginModalTest` encountered a genuine headless/proxy OAuth rendering limitation, `TestListener` automatically captured the viewport state and attached it to the Extent HTML Report:
![Automated Failure Screenshot Capture](docs/screenshots/automated-failure-capture.png)

---

## Framework Architecture

```text
Shreyas-Hybrid-QA-Framework/
├── .github/
│   ├── ISSUE_TEMPLATE/bug_report.md
│   └── workflows/
│       ├── ci-smoke.yml                  # Push, PR, and manual browser-selectable Smoke CI
│       └── nightly-regression.yml        # Scheduled Chrome + Firefox regression matrix
├── .vscode/
│   ├── extensions.json                   # Auto-prompts Extension Pack for Java & XML support
│   ├── settings.json                     # Java 25 compiler & TestNG runner settings
│   └── tasks.json                        # One-click Maven Compile, Smoke, Regression & Headed tasks
├── api-testing/                          # Postman Collection v2.1, Environment JSON, README
├── database-testing/                     # Local mock MySQL DDL, seed data, QA queries, README
├── docs/
│   ├── reports/                          # Archived real Extent HTML Report proof of work
│   └── screenshots/                      # Real Selenium execution & failure screenshots
├── performance-testing/                  # JMeter .jmx load test plan (localhost/staging only)
├── test-documentation/
│   ├── phase1-website-reconnaissance.md  # Live site inventory & constraints
│   ├── phase2-test-plan-and-strategy.md  # Test Plan (14 testing types + exploratory charters)
│   ├── ZigWheels_Test_Documentation.xlsx # 5-tab workbook: Dashboard, 20 Scenarios, 45 TCs, BVA/EP/DT, RTM
│   └── phase6-7-reporting-and-cross-browser-guide.md
├── src/main/java/com/zigwheels/
│   ├── base/BasePage.java                # Responsive visible-element helpers, JS fallbacks
│   ├── config/ConfigurationReader.java   # System property > env var > config.properties
│   ├── database/DatabaseUtility.java     # Parameterized JDBC utility (PreparedStatement)
│   ├── factory/
│   │   ├── DriverFactory.java            # ThreadLocal<WebDriver> session isolation
│   │   └── WebDriverFactory.java         # Chrome, Firefox, Edge configuration
│   ├── pages/                            # 8 Page Objects (Home, NewCars, NewBikes, Scooters, UsedCars, VehicleDetail, CompareBikes, LoginModal)
│   └── utilities/                        # WaitUtility, JavaScriptUtility, ScreenshotUtility, ExcelUtility, ExtentReportManager
├── src/test/
│   ├── java/com/zigwheels/
│   │   ├── base/BaseTest.java            # Per-test isolated browser setup/teardown
│   │   ├── dataproviders/ZigWheelsDataProviders.java
│   │   ├── listeners/TestListener.java   # Extent Report + automatic failure screenshot capture
│   │   └── tests/                        # 7 UI TestNG classes + 1 JDBC DatabaseValidationTest
│   └── resources/
│       ├── config/config.properties
│       ├── suites/                       # smoke.xml, regression.xml, cross-browser.xml
│       └── testdata/ZigWheelsTestData.xlsx
├── pom.xml
└── testng.xml
```

---

## Verified Execution Results (Honest Baseline)

| Suite / Module | Tool / Browser | Result | Notes |
| :--- | :--- | :--- | :--- |
| **Full UI Regression (`testng.xml`)** | Selenium + TestNG (Headless Chromium) | **22 Passed, 1 Failed, 0 Skipped** | `3m 34s`; Extent Report & Log4j2 logs verified |
| **Homepage & Navigation (`HomePageTest`)** | Chromium | `2 / 2 PASS` | Title, logo, primary menus, New Cars & return navigation |
| **Global Search (`SearchTest`)** | Chromium + Excel DataProvider | `5 / 5 PASS` | Data-driven (`Honda`, `Tata Punch`, `Royal Enfield`), E2E Tata Punch navigation, negative gibberish test |
| **New Cars, Bikes, EV & Scooters (`NewVehiclesTest`)** | Chromium | `4 / 4 PASS` | Listing tabs, cards, prices, loaded images, Electric & Upcoming Royal Enfield routes |
| **Used Cars (`UsedCarsTest`)** | Chromium + Excel DataProvider | `4 / 4 PASS` | City data-driven (`Pune`, `Mumbai`, `Delhi`) + Pune modal/listings/sort E2E |
| **Vehicle Details (`VehicleDetailTest`)** | Chromium + Excel DataProvider | `4 / 4 PASS` | Car, Bike, Scooter detail checks + Tata Punch Specs tab navigation |
| **Vehicle Comparisons (`CompareVehiclesTest`)** | Chromium + Excel DataProvider | `3 / 3 PASS` | Empty-submit negative check, Bike comparison + Hide Common Features toggle, Compare Cars route |
| **Login Modal (`LoginModalTest`)** | Chromium | `0 / 1 FAIL` | Genuine headless/proxy OAuth rendering limitation; failure screenshot captured automatically |
| **Cross-Browser (Firefox & Edge)** | `cross-browser.xml` | `NOT TESTED` locally | Configured in `WebDriverFactory.java` & GitHub Actions CI |
| **API Suite (`api-testing/`)** | Postman / Newman | `JSON VALID` / `NOT TESTED` CLI | Ready for Postman Desktop & Newman CI |
| **Database Suite (`database-testing/`)** | MySQL / JDBC (`DatabaseValidationTest`) | `COMPILED` / `NOT TESTED` live | Targets authorized local mock DB `zigwheels_qa_mock`; auto-skips if MySQL is offline |
| **Performance Suite (`performance-testing/`)** | Apache JMeter `.jmx` | `XML VALID` / `NOT TESTED` CLI | Defaults to `http://localhost:8080`; never run against production `zigwheels.com` |

---

## Installation & Running in VS Code

### 1. Prerequisites
Install the following tools and verify them in your terminal:
- **JDK 25 (Eclipse Temurin / Adoptium):** `java -version`
- **Apache Maven 3.9+:** `mvn -version`
- **Google Chrome** (Selenium Manager automatically resolves ChromeDriver)
- **Visual Studio Code**

### 2. Open & Configure in VS Code
1. Clone or unzip the project and open the `Shreyas-Hybrid-QA-Framework` folder in **VS Code** (`File -> Open Folder...`).
2. When VS Code prompts **"Do you want to install the recommended extensions for this repository?"**, click **Install** (this installs **Extension Pack for Java** `vscjava.vscode-java-pack` and **XML** `redhat.vscode-xml` defined in `.vscode/extensions.json`).
3. Wait a few seconds for Maven to sync dependencies (bottom-right status bar).

### 3. Run Tests Inside VS Code
- **Option A — Built-in VS Code Tasks (Recommended):**
  Press `Ctrl + Shift + P` (macOS: `Cmd + Shift + P`), select **`Tasks: Run Task`**, and choose one of the pre-configured tasks from `.vscode/tasks.json`:
  - `Maven: Compile Framework`
  - `TestNG: Run Smoke Suite (Headless Chrome)`
  - `TestNG: Run Smoke Suite (Visible Chrome)`
  - `TestNG: Run Full Regression (testng.xml)`
- **Option B — Test Runner UI:**
  Open the **Testing** sidebar (flask icon) in VS Code or open any test class under `src/test/java/com/zigwheels/tests/` and click the green **Run** triangle next to any `@Test` method.
- **Option C — Integrated Terminal (`Ctrl + ~`):**
  ```bash
  # 1. Compile all main and test sources
  mvn clean test-compile

  # 2. Run Smoke Suite (default headless Chrome)
  mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml

  # 3. Run Full Regression Suite
  mvn test -DsuiteXmlFile=testng.xml

  # 4. Run on a specific browser (chrome | firefox | edge) in headed mode
  mvn test -DsuiteXmlFile=src/test/resources/suites/smoke.xml -Dbrowser=chrome -Dheadless=false

  # 5. Run Parallel Cross-Browser Smoke Suite (Chrome + Firefox + Edge)
  mvn test -DsuiteXmlFile=src/test/resources/suites/cross-browser.xml
  ```

After execution, open the generated Extent HTML Report in `reports/ExtentReport_<timestamp>.html` and view logs in `reports/logs/automation.log`.

---

## Ethical Testing & Compliance Policy
- Read-only public browsing and non-destructive UI checks only.
- No CAPTCHA bypass, OAuth/2FA login bypass, or mobile OTP submission.
- No live dealer lead form submissions.
- Database tests target an authorized local mock MySQL schema only (`zigwheels_qa_mock`).
- JMeter load tests default to `http://localhost:8080` and must **never** target live `zigwheels.com`.

---

## Author
**Shreyas Koulage** — QA Automation Engineer & Java Test Architect
