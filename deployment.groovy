pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                bat 'pytest -v -s -p no:cacheprovider tests/test_sample.py --browser_type=firefox --is_thread_driver=true --is_parallel=true --alluredir=allure-results --clean-alluredir'
            }
        }
    }
    post {
        always {
            allure includeProperties: false, results: [[path: 'allure-results']]
        }
    }
}
