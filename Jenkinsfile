pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk   'JDK-17'
    }

    environment {
        ALLURE_RESULTS = 'target/allure-results'
    }

    stages {

        stage('Checkout') {
            steps {
                echo '========== Checking out code =========='
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo '========== Building project =========='
                sh 'mvn clean compile -B'
            }
        }

        stage('Smoke Tests') {
            steps {
                echo '========== Running Smoke Tests =========='
                sh '''
                    mvn test -B \
                    -Dsurefire.suiteXmlFiles=testng.xml \
                    -Dgroups=smoke
                '''
            }
            post {
                always {
                    echo 'Smoke tests complete'
                }
            }
        }

        stage('Regression Tests') {
            steps {
                echo '========== Running Regression Tests =========='
                sh 'mvn test -B'
            }
            post {
                always {
                    echo 'Regression tests complete'
                }
            }
        }

        stage('Generate Report') {
            steps {
                echo '========== Generating Allure Report =========='
                sh 'mvn allure:report -B'
            }
        }

    }

    post {
        always {
            echo '========== Pipeline Complete =========='
            archiveArtifacts artifacts: 'target/allure-results/**',
                             allowEmptyArchive: true
        }
        success {
            echo '✅ All tests passed'
        }
        failure {
            echo '❌ Tests failed — check Allure report'
        }
    }
}