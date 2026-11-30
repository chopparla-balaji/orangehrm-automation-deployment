# orangehrm-automation-deployment

![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-blue)
![Pipeline](https://img.shields.io/badge/Pipeline-Automation-green)
![Windows Agent](https://img.shields.io/badge/Windows-Agent-0078D4)
![Allure Report](https://img.shields.io/badge/Allure-Report-FF6B35)

Jenkins SCM deployment configuration for the **OrangeHRM Automation Framework** (CI/CD pipeline execution and test automation through Jenkins).

## Pipeline

`Jenkinsfile` runs on a Windows agent:

1. **Connect git repo** — clones the OrangeHRM Automation Framework repository from GitHub.
2. **Execute scripts with parallel mode** — runs Pytest tests with Firefox driver in parallel mode, generates Allure report results into `allure-results/`.

## Prerequisites

- Windows agent with Python, `pytest`, and `allure-pytest`.
- Firefox and matching geckodriver.
- Allure Jenkins Plugin and Commandline tool configured.

## Usage

Create a Jenkins **Pipeline** job using `Jenkinsfile`, check out the test repo, set the target test path in the pipeline's pytest command, run, and open the **Allure Report**.



