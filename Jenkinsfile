pipeline {
    agent any
    stages {
        stage('Connect git repo') {
            steps {
                dir('Orangehrm') {
                    git branch: 'main',
                    url: 'https://github.com/chopparla-balaji/orangehrm-automation-framework'
                }
            }
        }
        stage('Execute OrangeHRM automation test scripts') {
            steps {
               dir('Orangehrm') {
                    bat 'pytest -v -s -p no:cacheprovider tests/test_sample.py --alluredir=allure-results --clean-alluredir'
               }
            }
        }
    }
}