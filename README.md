# DevOps CI/CD Framework

Java API test project with Maven, TestNG, Allure reporting, Docker, and CI/CD
examples for GitHub Actions and Jenkins.

## Requirements

- Java 17
- Maven

## Configuration

The default suite starts a local WireMock API fixture automatically; no network
access or API key is required. To run against a real API, set `BASE_URL` to its
root URL and, if required, `API_KEY` in the shell. Java reads process environment
variables directly; copying `.env.example` to `.env` does not load it automatically.

```powershell
$env:BASE_URL = "https://your-api.example"
$env:API_KEY = "<your API key>"
```

## Run

```powershell
mvn clean test
```

Allure results are written under `allure-results/`.