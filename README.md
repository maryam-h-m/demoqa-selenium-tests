# DemoQA Selenium Test Automation

This project contains automated UI tests for [DemoQA](https://demoqa.com), built using:

- Java
- Selenium WebDriver
- TestNG
- Maven

## 📌 Project Goal

The goal of this project is to practice and demonstrate:

- UI test automation using Selenium
- Test structuring with TestNG
- Page Object Model (POM) design pattern
- Clean and maintainable test architecture

## 🏗️ Project Structure

- `src/main/java` → Page Objects and base classes
- `src/test/java` → Test classes

Key packages:
- `base` → shared setup and test utilities
- `pages` → page object classes
- `tests` → test cases (e.g., smoke, feature tests)

## 🚀 Getting Started

### Prerequisites

- Java 17+ (or your version)
- Maven
- Chrome browser

### Run tests

```
mvn clean test
```

Tests are executed using TestNG via Maven.

## 🧪 Example Test

A simple smoke test is included to:
- open the homepage
- verify the page title

This ensures the application is reachable and the test setup is working correctly.

## 🧩 Future Improvements

- Add more page objects
- Expand test coverage
- Introduce utilities (waits, config handling)
- Add reporting (e.g., Allure)
- Cross-browser testing

## 📖 Notes

This project is being built incrementally with clean commit history to reflect best practices in test automation development.