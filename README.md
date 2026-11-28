# \# orangehrm-automation-deployment

# 

# Jenkins SCM deployment configuration for the \*\*OrangeHRM Automation Framework\*\* (CI/CD pipeline execution and test automation through Jenkins).

# 

# \## Pipeline

# 

# `deployment.groovy` runs on a Windows agent:

# 

# 1\. \*\*Test\*\* — runs the configured Pytest tests (Firefox, parallel) into `allure-results/`.

# 2\. \*\*Post\*\* — publishes an Allure report, even on failure.

# 

# \## Prerequisites

# 

# \- Windows agent with Python, `pytest`, and `allure-pytest`.

# \- Firefox and matching geckodriver.

# \- Allure Jenkins Plugin and Commandline tool configured.

# 

# \## Usage

# 

# Create a Jenkins \*\*Pipeline\*\* job using `deployment.groovy`, check out the test repo, set the target test path in the pipeline's pytest command, run, and open the \*\*Allure Report\*\*.



