# IMDB E2E Test Automation Framework

A Spring Boot-based E2E test automation framework for testing IMDB functionality using BDD approach.

## Tech Stack

- **Java** - Programming language
- **Spring Boot 3.5.6** - Application framework and dependency injection
- **Cucumber 7.30.0** - BDD framework for writing test scenarios in Gherkin syntax
- **Selenide 7.11.1** - Browser automation library (wrapper around Selenium WebDriver)
- **TestNG 7.10.2** - Test execution framework
- **Allure 2.30.0** - Test reporting framework
- **Gradle** - Build tool and dependency management
- **Lombok 1.18.42** - Reduces boilerplate code

## Prerequisites

- Java 17 or higher
- Chrome browser (or configure different browser in `application.yaml`)

## Project Structure

```
src/
├── main/
│   ├── java/com/luminor/qa/e2e/
│   │   ├── config/           # Configuration classes
│   │   ├── pages/            # Page Object Model classes
│   │   └── steps/            # Cucumber step definitions
│   └── resources/
│       └── application.yaml  # Application configuration
└── test/
    ├── java/com/luminor/qa/e2e/
    │   ├── hooks/            # Cucumber hooks (setup/teardown)
    │   └── runners/          # TestNG + Cucumber test runner
    └── resources/
        └── features/         # Gherkin feature files
```

## Running Tests

### Run All Tests

```bash
./gradlew test
```

### Clean and Run Tests

```bash
./gradlew clean test
```

### Run Tests and Generate Allure Report

```bash
./gradlew clean test allureReport
```

After running this command, the Allure report will be generated in:
```
build/reports/allure-report/allureReport/index.html
```

### View Allure Report in Browser

```bash
./gradlew allureServe
```

This command will automatically generate the report and open it in your default browser.

## Configuration

Test configuration can be modified in `src/main/resources/application.yaml`:

- **Browser settings**: browser type, window size, headless mode
- **Timeouts**: page load timeout, element wait timeout
- **Base URLs**: application URLs
- **Screenshots**: automatic screenshot capture on failure

## Test Tags

Tests are filtered by tags defined in feature files. Currently, only scenarios tagged with `@test` will be executed.

To run specific tags, modify the `tags` parameter in `TestRunner.java`.

## Reports

The framework generates multiple types of reports:

1. **Allure Report** - `build/reports/allure-report/allureReport/index.html`
2. **Cucumber HTML Report** - `build/reports/cucumber/cucumber-report.html`
3. **Cucumber JSON Report** - `build/reports/cucumber/cucumber.json`

Screenshots are automatically captured on test failures and attached to both Cucumber and Allure reports.

## Writing New Tests

1. Create a feature file in `src/test/resources/features/` with `@test` tag
2. Create page object class extending `BasePage` in `src/main/java/com/luminor/qa/e2e/pages/` (annotate with `@Component`)
3. Create step definitions in `src/main/java/com/luminor/qa/e2e/steps/` (do NOT use `@Component` - managed by Cucumber-Spring)
4. Use constructor injection with `@RequiredArgsConstructor` to inject dependencies

## Additional Commands

### Build Project

```bash
./gradlew build
```

### Clean Build Artifacts

```bash
./gradlew clean
```

## Notes

- Browser is automatically closed after each test scenario
- TestNG suite configuration is defined in `testng.xml`
- Feature files must be placed in `src/test/resources/features/`
- Step definitions are automatically discovered via the `glue` parameter in `TestRunner.java`