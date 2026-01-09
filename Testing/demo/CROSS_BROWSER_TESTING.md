# Cross-Browser Testing Guide

This project supports cross-browser testing with Chrome and Firefox.

## Running Tests on Different Browsers

### Chrome (Default)
```bash
mvn test
```

Or explicitly:
```bash
mvn test -Dbrowser=chrome
```

### Firefox
```bash
mvn test -Dbrowser=firefox
```

## Running Specific Test Class

### Chrome
```bash
mvn test -Dtest=LoginTests -Dbrowser=chrome
```

### Firefox
```bash
mvn test -Dtest=LoginTests -Dbrowser=firefox
```

## Running All Tests on All Browsers
```bash
mvn test -Dbrowser=chrome && mvn test -Dbrowser=firefox
```

## Prerequisites
Make sure you have the following drivers installed:
- ChromeDriver (for Chrome)
- GeckoDriver (for Firefox)

Selenium Manager will automatically download the required drivers if they're not found.
