pipeline {
    agent any

    stages {

        stage('Detect Project Type') {
            steps {
                script {
                    if (fileExists('pom.xml')) {
                        env.PROJECT_TYPE = 'maven'
                    } else if (fileExists('requirements.txt')) {
                        env.PROJECT_TYPE = 'python'
                    } else if (fileExists('package.json')) {
                        env.PROJECT_TYPE = 'node'
                    } else {
                        error('No dependency file found')
                    }
                    echo "Project type: ${env.PROJECT_TYPE}"
                }
            }
        }

        stage('Build') {
            steps {
                script {
                    if (env.PROJECT_TYPE == 'python') {
                        sh 'pip install -r requirements.txt'
                    } else if (env.PROJECT_TYPE == 'maven') {
                        sh 'mvn clean install -DskipTests'
                    } else if (env.PROJECT_TYPE == 'node') {
                        sh 'npm install'
                    }
                }
            }
        }

        stage('Test') {
            steps {
                script {
                    if (env.PROJECT_TYPE == 'python') {
                        sh 'python -m pytest tests/ -v'
                    } else if (env.PROJECT_TYPE == 'maven') {
                        sh 'mvn test'
                    } else if (env.PROJECT_TYPE == 'node') {
                        sh 'npm test'
                    }
                }
            }
        }

    }

    post {
        failure {
            echo '[GUARDIAN] Build FAILED — RAG will suggest fix'
        }
        success {
            echo '[GUARDIAN] Build PASSED'
        }
    }
}
