# E-Commerce Automation Testing Framework

An end-to-end software testing project combining UI automation, Python automation, database validation, ETL processing, API testing, BDD testing, performance testing, and CI/CD integration.

## Project Overview

This project demonstrates an integrated automation testing framework designed to validate an e-commerce application through multiple testing approaches.

It combines Java-based Selenium automation, Python testing, database validation, Excel-to-H2 ETL processing, and performance testing using Apache JMeter. Jenkins is used to automate the build, test execution, and report publishing process.

## Key Features

- Browser automation using Selenium WebDriver
- Java automation testing with TestNG
- Python-based automation testing
- Page Object Model (POM) design approach
- API testing and validation
- Database testing using SQL
- BDD testing using Cucumber and Gherkin
- Excel-to-H2 ETL data processing
- Invalid data validation and rejection reporting
- Performance testing using Apache JMeter
- CI/CD pipeline automation using Jenkins
- Automated TestNG and JMeter HTML report publishing

## Technology Stack

| Category | Technologies |
|---|---|
| Programming | Java, Python |
| UI Automation | Selenium WebDriver |
| Test Framework | TestNG, Pytest |
| BDD | Cucumber, Gherkin |
| Build Tool | Maven |
| Database | H2, SQL |
| ETL | Apache POI, JDBC |
| Performance Testing | Apache JMeter |
| CI/CD | Jenkins |
| Version Control | Git, GitHub |

## Project Modules

### 1. Java Selenium Automation
- Automates browser-based test scenarios.
- Uses Selenium WebDriver.
- Organizes test code using Page Object Model.
- Executes test cases through TestNG.

### 2. Python Automation
- Executes automated test cases using Python.
- Uses Pytest for test execution and reporting.

### 3. API and Database Testing
- Performs API validation.
- Verifies database operations and SQL queries.

### 4. BDD Testing
- Uses Cucumber and Gherkin.
- Organizes test scenarios in a readable Given-When-Then format.

### 5. ETL Data Processing
- Reads product information from Excel.
- Validates product records.
- Loads valid records into an H2 database.
- Rejects invalid records and generates a rejection CSV report.

**ETL verification:** 3 valid records loaded and 3 invalid records rejected.

### 6. Performance Testing
- Uses Apache JMeter for load testing.
- Executes test plans in non-GUI mode.
- Generates HTML performance reports.

## Jenkins CI/CD Pipeline

The Jenkins pipeline automates the following stages:

1. Checkout source code from GitHub.
2. Build the Maven project.
3. Execute the Excel-to-H2 ETL pipeline.
4. Run automation tests.
5. Publish test results.
6. Publish TestNG HTML reports.
7. Execute JMeter performance tests.
8. Publish JMeter HTML reports.

## Test Execution

Run Maven automation tests:

```bash
mvn clean test
```

## JMeter Performance Testing

Execute the JMeter test plan in non-GUI mode:

```bash
jmeter -n -t "jmeter/ECommerce Load Test.jmx" -l "jmeter/results/jenkins-run.jtl" -e -o "jmeter/results/jenkins-html-report"
```

## Verified Test Results

| Testing Area | Result |
|---|---:|
| Java/Maven tests | 15 passed |
| Python tests | 5 passed |
| Cucumber scenarios | 2 passed |
| SQL tests | 2 passed |
| ETL valid records | 3 loaded |
| ETL invalid records | 3 rejected |
| JMeter requests | 10 |
| JMeter errors | 0 |

**Jenkins Build #6:** SUCCESS

**JMeter Build #6 results:** 10 requests, 0% errors, average response time 99 ms.

## Reports

The Jenkins pipeline publishes:

- TestNG HTML Report
- JUnit test results
- JMeter HTML Performance Report

## Repository

[GitHub - HCL Automation Testing Project](https://github.com/Mugunthandk/hclsampleproject)

## Author

**Mugunthan DK**  
B.Tech Information Technology

