# 🧪 OrangeHRM Selenium Automation Framework

A professional **hybrid test automation framework** built with Java, Selenium 4, TestNG and RestAssured — targeting the [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com) application.

---

## 🏗️ Project Structure

```
selenium-orangehrm/
├── pom.xml                                         # Maven dependencies
├── testng.xml                                      # Suite configuration
├── .github/workflows/selenium-tests.yml           # CI/CD pipeline
│
├── src/main/java/com/orangehrm/
│   ├── config/     ConfigReader.java               # Reads config.properties
│   ├── driver/     DriverManager.java              # ThreadLocal WebDriver
│   ├── pages/      BasePage.java                   # Abstract page parent
│   │               LoginPage.java
│   │               DashboardPage.java
│   │               MyInfoPage.java
│   ├── utils/      WaitUtils.java                  # Explicit waits
│   │               ScreenshotUtils.java            # Screenshot capture
│   │               ExcelUtils.java                 # Apache POI data reader
│   ├── constants/  AppConstants.java               # All magic strings
│   └── listeners/  ExtentReportListener.java       # Auto HTML reporting
│
├── src/test/java/com/orangehrm/
│   ├── base/       BaseTest.java                   # @BeforeMethod / @AfterMethod
│   └── tests/      LoginTest.java    (7 test cases)
│                   DashboardTest.java(6 test cases)
│                   MyInfoTest.java   (3 test cases)
│                   SearchTest.java   (2 test cases)
│
├── src/test/resources/
│   ├── config.properties                           # URLs, browser, timeouts
│   ├── log4j2.xml                                  # Logging config
│   └── data/  TestData.xlsx                        # Excel test data
│
└── reports/
    ├── ExtentReport.html                           # Auto-generated HTML report
    ├── test-run.log                                # Log4j2 log file
    └── screenshots/                               # Failure screenshots
```

---

## 🚀 Getting Started

### Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 17+ |
| Maven | 3.8+ |
| Chrome | Latest |
| Git | Any |

### Clone & Run

```bash
# 1. Clone the repo
git clone https://github.com/your-org/selenium-orangehrm.git
cd selenium-orangehrm

# 2. Run all tests (headed Chrome)
mvn clean test

# 3. Run headless (for CI)
mvn clean test -Dheadless=true

# 4. Run only smoke tests
mvn clean test -Dgroups=smoke

# 5. Run on Firefox
mvn clean test -Dbrowser=firefox

# 6. Run specific test class
mvn clean test -Dtest=LoginTest
```

---

## ⚙️ Configuration

All settings are in `src/test/resources/config.properties`.
Override any value via Maven `-D` system properties:

```bash
mvn test -Dbrowser=firefox -Dheadless=true -Denv=staging
```

| Property | Default | Description |
|----------|---------|-------------|
| `base.url` | OrangeHRM Demo URL | Application under test |
| `browser` | chrome | chrome / firefox / edge |
| `headless` | false | Run without browser UI |
| `explicit.wait` | 15 | Seconds for WebDriverWait |

---

## 🧪 Test Cases

### LoginTest (7 cases)
| ID | Description | Group |
|----|-------------|-------|
| TC_LGN_001 | Valid credentials → dashboard redirect | smoke, regression |
| TC_LGN_002 | Invalid credentials → error message | smoke, regression |
| TC_LGN_003 | Empty username → Required validation | regression |
| TC_LGN_004 | Empty password → Required validation | regression |
| TC_LGN_005 | Data-driven login from Excel | regression |
| TC_LGN_006 | Login page UI elements visible | smoke |
| TC_LGN_007 | Logout → back to login page | smoke, regression |

### DashboardTest (6 cases)
| ID | Description | Group |
|----|-------------|-------|
| TC_DASH_001 | Dashboard header after login | smoke, regression |
| TC_DASH_002 | All nav menu items present | regression |
| TC_DASH_003 | Username visible in top bar | smoke, regression |
| TC_DASH_004 | Dashboard widgets rendered | regression |
| TC_DASH_005 | Navigate to Admin module | regression |
| TC_DASH_006 | Navigate to My Info module | regression |

### MyInfoTest (3 cases) + SearchTest (2 cases)

---

## 📊 Reports

After running tests, open the HTML report:

```
reports/ExtentReport.html
```

The report includes:
- ✅ Pass / ❌ Fail / ⚠️ Skip counts
- Per-test step logs
- Failure screenshots embedded
- System info (browser, OS, environment)

---

## 🔑 Key Patterns Used

| Pattern | Implementation |
|---------|---------------|
| Page Object Model | `LoginPage`, `DashboardPage`, `MyInfoPage` extend `BasePage` |
| ThreadLocal Driver | `DriverManager` — thread-safe parallel execution |
| Singleton Config | `ConfigReader.getInstance()` |
| Fluent API | Page methods return `this` for chaining |
| Data-Driven | `@DataProvider` + `ExcelUtils` (Apache POI) |
| Soft Assertions | `SoftAssertions` from AssertJ |
| Auto Reporting | `ExtentReportListener` implements `ITestListener` |

---

## 🌐 Application Under Test

**OrangeHRM Open Source Demo**
- URL: https://opensource-demo.orangehrmlive.com
- Username: `Admin`
- Password: `admin123`
