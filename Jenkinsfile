pipeline {
    agent { label 'random-node' }

    tools {
        maven 'Maven'
    }

    stages {

        stage('Build') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Run App') {
            steps {
                bat 'java -cp target/FactorialApp-1.0-SNAPSHOT.jar com.example.App'
            }
        }
    }
}
