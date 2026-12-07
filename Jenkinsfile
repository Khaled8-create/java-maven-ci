
pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compilation') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Tests JUnit') {
            steps {
                bat 'mvn test'
            }
        }

        stage('JaCoCo et Packaging') {
            steps {
                bat 'mvn verify'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'

            archiveArtifacts(
                artifacts: 'target/site/jacoco/**/*,target/*.jar',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'Pipeline execute avec succes'
        }

        failure {
            echo 'Echec du pipeline'
        }
    }
}
