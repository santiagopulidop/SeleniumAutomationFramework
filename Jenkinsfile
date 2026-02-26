pipeline {
    agent {
        docker {
            image 'markhobson/maven-chrome:jdk-17'
            args '-v /tmp:/tmp'
        }
    }

    stages {
        stage('Compile & Test Execution') {
            steps {
                sh 'mvn clean test -Dheadless=true'
            }
        }
    }

    post {
        always {
            allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']]
        }

        success {
            echo 'SUCCESS: All automated tests passed successfully.'
        }

        failure {
            echo 'FAILURE: Some tests failed. Please check the Allure Report for details.'
        }

        cleanup {
            cleanWs()
        }
    }
}
