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
        stage('Execute scripts with parallel mode') {
            steps {
               dir('Orangehrm') {
                    bat 'pytest -v -s -p no:cacheprovider tests/test_sample.py --browser_type=firefox --is_normal_driver=true --is_parallel=true --alluredir=allure-results --clean-alluredir'
               }
            }
        }
    }
}