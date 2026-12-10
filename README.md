# Dockerized Test Automation
Update here

[![UI Tests](https://github.com/El-Gibbor/dockerized-test-automation/actions/workflows/tests.yml/badge.svg)](https://github.com/El-Gibbor/dockerized-test-automation/actions/workflows/tests.yml)

Selenium WebDriver UI tests for [Swag Labs](https://www.saucedemo.com/), packaged in a Docker image and run in GitHub Actions.

## Stack

- Java 21, Maven
- Selenium WebDriver 4, JUnit 5
- Chromium + chromedriver (inside the container)
- Docker, GitHub Actions

## Test coverage

| Feature  | Scenarios |
| -------- | --------- |
| Login    | Valid login, wrong password, unknown user, empty username, empty password, locked-out user, logout |
| Cart     | Badge count, items listed in cart, remove from inventory, remove from cart, cart persists after continue shopping |
| Checkout | Complete order, subtotal matches item prices, first name / last name / postal code required |

## Run with Docker

```bash
docker build -t saucedemo-tests .
docker run --rm saucedemo-tests
```

Run a single feature by tag:

```bash
docker run --rm saucedemo-tests test -Dgroups=checkout
```

Keep the reports after a run:

```bash
docker run --name saucedemo-run saucedemo-tests
docker cp saucedemo-run:/app/target/surefire-reports ./reports
docker rm saucedemo-run
```

The container exits with `0` when all tests pass and `1` when any fail.

## Configuration

| Variable        | Default                       | Purpose                        |
| --------------- | ----------------------------- | ------------------------------ |
| `BASE_URL`      | `https://www.saucedemo.com/`  | Application under test         |
| `HEADLESS`      | `true`                        | Run Chrome without a window    |
| `WAIT_SECONDS`  | `15`                          | Explicit wait timeout          |
| `CHROME_BINARY` | `/usr/bin/chromium` in image  | Browser binary path            |

```bash
docker run --rm -e WAIT_SECONDS=20 saucedemo-tests
```

## Run locally (without Docker)

Requires Java 21, Maven and Google Chrome.

```bash
mvn test
HEADLESS=false mvn test -Dgroups=login
```

## CI pipeline

`.github/workflows/tests.yml` runs on every push and pull request to `main`, and on manual dispatch:

1. Builds the Docker image with layer caching
2. Runs the test suite in the container
3. Copies the JUnit reports out of the container
4. Publishes a test results summary and uploads the reports as an artifact
