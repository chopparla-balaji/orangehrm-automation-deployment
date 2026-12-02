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
        stage('Install packages') {
            steps {
                dir('Orangehrm') {
                    bat 'pip install -r requirements.txt'
                }
            }
        }
        stage('Execute OrangeHRM automation test scripts') {
            steps {
               dir('Orangehrm') {
                    bat 'pytest -v -s -p no:cacheprovider tests/test_sample.py --browser_type=chrome --alluredir=allure-results --clean-alluredir'
               }
            }
        }
    }
}