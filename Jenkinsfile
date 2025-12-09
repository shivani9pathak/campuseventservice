pipeline {
    agent any

    tools {
        maven "Maven3"
        jdk "JDK21"
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/shivani9pathak/campuseventservice.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -DskipTests clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t campuseventservice:latest .'
            }
        }

        stage('Tag & Push to Docker Hub') {
            steps {
                withCredentials([string(credentialsId: 'dockerhub-token', variable: 'TOKEN')]) {
                    sh """
                        echo $TOKEN | docker login -u shivanipathak9 --password-stdin
                        docker tag campuseventservice:latest shivanipathak9/campuseventservice:latest
                        docker push shivanipathak9/campuseventservice:latest
                    """
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/deployment.yaml'
                sh 'kubectl apply -f k8s/service.yaml'
            }
        }
    }
}
