
pipeline {
    agent any

    tools {
        maven 'Maven-3.10.2'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Running Automation Tests'
                bat 'mvn test'
            }
        }

        stage('Publish Test Results') {
            steps {
                junit '**/target/surefire-reports/*.xml'
            }
        }

        stage('Publish TestNG HTML Report') {
            steps {
                publishHTML(target: [
                    reportDir: 'target/surefire-reports',
                    reportFiles: 'index.html',
                    reportName: 'TestNG HTML Report',
                    keepAll: true,
                    alwaysLinkToLastBuild: true,
                    allowMissing: true
                ])
            }
        }

        stage('Run JMeter Performance Test') {
            steps {
                echo 'JMeter configuration pending for college PC'
            }
        }
    }

    post {
        always {
            echo 'Automation Pipeline Completed'
        }

        success {
            echo 'All tests passed!'
        }

        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
