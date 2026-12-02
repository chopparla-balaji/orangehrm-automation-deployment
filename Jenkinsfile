pipeline {
    agent {
        label 'windows'
    }
    stages {
        stage('Connect GitHub Repository') {
            steps {
                dir('Orangehrm') {
                    url: 'https://github.com/chopparla-balaji/orangehrm-automation-framework',
                    git branch: 'main'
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
                    bat 'pytest -v -s -p no:cacheprovider tests/ --browser_type=chrome --alluredir=allure-results --clean-alluredir'
               }
            }
        }
    }
}