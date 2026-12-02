
# OrangeHRM Automation Deployment

![Jenkins](https://img.shields.io/badge/Jenkins-CI%2FCD-blue)
![Pipeline](https://img.shields.io/badge/Pipeline-Automation-green)
![Windows Agent](https://img.shields.io/badge/Windows-Agent-0078D4)
![Python](https://img.shields.io/badge/Python-3.11+-blue)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A)
![Allure Report](https://img.shields.io/badge/Allure-Report-FF6B35)

## Project Overview

This repository contains the Jenkins pipeline configuration for the OrangeHRM Automation Framework.

It automates test execution using Pytest and Selenium on a Windows agent and generates Allure test results.

---

## Pipeline Stages

1. **Connect Git Repository** – Clones the OrangeHRM Automation Framework from GitHub into the `Orangehrm/` directory.
2. **Install Packages** – Installs all required Python dependencies from `requirements.txt`.
3. **Execute OrangeHRM Automation Test Scripts** – Runs Pytest test cases sequentially using Chrome and stores results in `allure-results/`.

---

## Prerequisites

- Jenkins with a Windows agent.
- Python and pip installed on the agent.
- Chrome browser and compatible ChromeDriver.
- Allure Jenkins Plugin and Commandline configured in Jenkins.

---

## Usage

1. Create a Jenkins Pipeline job.
2. Configure the GitHub repository URL: `https://github.com/chopparla-balaji/orangehrm-automation-deployment`
3. Select the `main` branch.
4. Set the script path to `Jenkinsfile`.
5. Run the Jenkins pipeline.
6. Check the test execution results and Allure report.

---

## Test Execution Command

```bash
pytest -v -s -p no:cacheprovider tests/test_sample.py --browser_type=chrome --alluredir=allure-results --clean-alluredir
```

---

## Framework Repository

The automation framework is maintained separately:

**[orangehrm-automation-framework](https://github.com/chopparla-balaji/orangehrm-automation-framework)**

---

## Tools & Technologies

- Jenkins
- Python
- Pytest
- Selenium
- Chrome
- Allure
- Git & GitHub

---

**Purpose:** Automating OrangeHRM test execution and reporting through Jenkins CI/CD.
