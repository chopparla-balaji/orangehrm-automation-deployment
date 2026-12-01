
# OrangeHRM Automation Deployment

![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-blue)
![Pipeline](https://img.shields.io/badge/Pipeline-Automation-green)
![Windows Agent](https://img.shields.io/badge/Windows-Agent-0078D4)
![Allure Report](https://img.shields.io/badge/Allure-Report-FF6B35)

## Project Overview

This repository contains the Jenkins pipeline configuration for the OrangeHRM Automation Framework.

It automates test execution using Pytest and Selenium on a Windows agent and generates Allure test results.

## Pipeline Stages

1. **Connect Git Repository** – Clones the OrangeHRM Automation Framework from GitHub.
2. **Execute Test Scripts** – Runs Pytest test cases sequentially using Firefox.
3. **Generate Allure Results** – Stores test results in the `allure-results/` directory.

## Prerequisites

- Jenkins with a Windows agent.
- Python and required packages (`pytest`, `selenium`, `allure-pytest`).
- Firefox and compatible GeckoDriver.
- Allure Jenkins Plugin and Commandline configured in Jenkins.

## Usage

1. Create a Jenkins Pipeline job.
2. Configure the GitHub repository.
3. Select the `main` branch.
4. Set the script path to `Jenkinsfile`.
5. Run the Jenkins pipeline.
6. Check the test execution results and Allure report.

## Test Execution Command

```bash
pytest -v -s -p no:cacheprovider tests/test_sample.py --alluredir=allure-results --clean-alluredir
```

## Tools & Technologies

- Jenkins
- Python
- Pytest
- Selenium
- Firefox
- Allure
- Git & GitHub

---

**Purpose:** Automating OrangeHRM test execution and reporting through Jenkins CI/CD.
