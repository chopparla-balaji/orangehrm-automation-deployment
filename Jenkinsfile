pipeline {
    agent {
        label 'windows'
    }
    stages {
        stage('Connect Git Repository') {
            steps {
                dir('Orangehrm') {
                    git branch: 'main',
                    url: 'https://github.com/chopparla-balaji/orangehrm-automation-framework'
                }
            }
        }
        stage('Install Packages') {
            steps {
                dir('Orangehrm') {
                    bat 'pip install -r requirements.txt'
                }
            }
        }
        stage('Execute OrangeHRM Automation Test Scripts') {
            steps {
               dir('Orangehrm') {
                    bat 'pytest -v -s -p no:cacheprovider tests/test_sample.py --browser_type=chrome --alluredir=allure-results --clean-alluredir'
               }
            }
        }
    }
}