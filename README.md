# Cucumber Selenium TestNG Framework

This project is a basic automation framework built using:

- Java
- Selenium WebDriver
- Cucumber (BDD)
- TestNG
- Maven

## Features

- Page Object Model (POM) design
- Cucumber Feature files with Scenario Outline and DataTable
- Hooks for driver setup and teardown
- ThreadLocal WebDriver for parallel execution
- TestNG integration
- Parallel execution using testng.xml
- Maven Surefire integration

## Project Structure

- hooks → Driver setup and teardown
- pages → Page Object classes
- stepDefinitions → Cucumber step definitions
- runner → Test runner class
- utils → DriverManager (ThreadLocal implementation)

## How to Run

Run using Maven:

