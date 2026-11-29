# DevOps CI/CD Framework

Java API test project with Maven, TestNG, Allure reporting, Docker, and CI/CD
examples for GitHub Actions and Jenkins.

## Requirements

- Java 17
- Maven
- An API key accepted by the configured ReqRes test API

## Configuration

Set `API_KEY` in the shell before running tests. Java reads process environment
variables directly; copying `.env.example` to `.env` does not load it automatically.
For GitHub Actions, configure the repository secret `API_KEY`.

```powershell
$env:API_KEY = "<your API key>"
```

## Run

```powershell
mvn clean test
```

Allure results are written under `allure-results/`.