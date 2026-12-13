# Quality Engineering Strategy

## Purpose and scope

This portfolio demonstrates complementary quality practices across UI, API,
contracts, data, mobile, performance, security, delivery, and AI-assisted QA.
The repositories are independent examples, not one integrated production
system. Their individual READMEs and workflows describe the validation that
actually runs.

## Test-layer strategy

| Layer | Use it for | Portfolio examples |
|---|---|---|
| Unit/component | Fast deterministic rules and framework behavior | DataProcessor, AI selector logic |
| API/service | Request behavior, negative cases, schema and data contracts | REST API, GraphQL, BDD API |
| Consumer/provider contract | Compatibility across service boundaries | Pact |
| Database | Persistence, CRUD, constraints, and data correctness | Database Testing |
| Browser UI | Critical user journeys and cross-browser behavior | Selenium, Playwright, Cypress |
| Mobile UI | Critical Android journeys on controlled emulator/device profiles | Appium |
| Performance | Capacity and latency under a stated workload | k6, JMeter |
| Security | Focused defensive checks and dependency hygiene | Security Testing |
| AI evaluation | Model/prompt quality, safety, and change regression | AI-Powered QA, Agentic QA |

Prefer the lowest test layer that provides meaningful confidence. Keep UI
end-to-end suites focused on a small number of high-value journeys; do not
re-verify every API rule through a browser.

## UI framework comparison

The Selenium and Playwright projects are intentionally kept equally visible.
Both exercise the same local login fixture, making the examples comparable
without claiming that either tool is universally better.

- Selenium is a good fit when a team already depends on the WebDriver ecosystem,
  shared Grid infrastructure, or its existing browser/device integrations.
- Playwright is a good fit when browser-context isolation, built-in action
  waiting, and trace-based diagnostics align with the team's needs.

Choose based on the application, existing team skills, supported browsers and
devices, infrastructure, and maintenance evidence. Compare flake rate,
diagnostic time, execution time, and maintenance cost before recommending one.

## Pipeline gates

### Pull requests

- Run unit, API/contract, and focused UI smoke checks for changed components.
- Keep fixtures local and deterministic where possible.
- Publish test reports and preserve failure evidence.
- Fail on test failures, invalid contracts, security-policy violations, or
  documented quality thresholds.

### Scheduled and release validation

- Run broader regression and supported-browser coverage.
- Run mobile tests on a pinned emulator profile.
- Run performance scenarios only against controlled, authorized targets.
- Run the full regression suite before release; AI-based selection must not
  silently remove mandatory or release-critical tests.

## Reliability and test-data policy

- Use explicit waits and deterministic setup/cleanup.
- Make tests independent and safe for parallel execution before enabling
  parallelism.
- Retry only transient infrastructure failures; retain the first failure and
  label retries. A retry is not a pass-quality signal.
- Quarantine flaky tests with an owner and a removal date; do not make
  quarantine a permanent substitute for repair.
- Use synthetic or disposable test data. Never commit credentials or production
  user data.

## AI quality and safety

- Record dataset, prompt, and model versions with each evaluation report.
- Evaluate task-specific precision and recall, including false negatives; also
  track selection reduction, latency, and cost for live-provider runs.
- Keep mandatory tests in every selected set. If output is invalid or the
  model/provider fails, run the full suite and record the fallback reason.
- Until a benchmark meets its agreed recall threshold, keep AI selection
  advisory and run the complete regression suite.
- Treat ticket text as untrusted input. Test prompt injection, data exposure,
  unsafe generation, and incorrect traceability.
- Require human review before generated scenarios or step definitions are
  adopted or executed.
- An LLM judge may assist evaluation but must not be the only release oracle.

## Reporting and evidence

Every CI workflow should make it easy to answer:

1. What ran, against which environment and version?
2. Which tests failed, and what artifacts explain the failure?
3. Did a retry occur, and did a locator heal?
4. Which quality threshold failed?
5. Is the run a local fixture demonstration or an authorized real-system test?

Attach reports, screenshots, page source, logs, and evaluation JSON only when
they are safe to retain. Review artifacts for secrets and personal data.

## Portfolio repository map

- UI: [Selenium](https://github.com/gaurav2725-qa/selenium-enterprise-framework),
  [Playwright](https://github.com/gaurav2725-qa/playwright-enterprise-framework),
  [Cypress](https://github.com/gaurav2725-qa/cypress-e2e-framework),
  [Healenium](https://github.com/gaurav2725-qa/healenium-framework), and
  [Appium](https://github.com/gaurav2725-qa/appium-mobile-framework).
- API/contracts: [REST API](https://github.com/gaurav2725-qa/rest-api-automation-framework),
  [GraphQL](https://github.com/gaurav2725-qa/graphql-testing-framework),
  [Pact](https://github.com/gaurav2725-qa/pact-contract-testing-framework), and
  [BDD](https://github.com/gaurav2725-qa/bdd-automation-framework).
- Data/performance/security: [Database](https://github.com/gaurav2725-qa/database-testing-framework),
  [k6](https://github.com/gaurav2725-qa/k6-performance-testing-framework),
  [JMeter](https://github.com/gaurav2725-qa/jmeter-performance-testing-framework),
  and [Security](https://github.com/gaurav2725-qa/security-testing-framework).
- AI/workflow: [AI test selection](https://github.com/gaurav2725-qa/ai-powered-qa-framework),
  [agentic QA](https://github.com/gaurav2725-qa/agentic-qa-orchestration), and
  [n8n QA workflow](https://github.com/gaurav2725-qa/n8n-qa-workflow-automation).
- Delivery: [DevOps CI/CD](https://github.com/gaurav2725-qa/devops-cicd-framework).
