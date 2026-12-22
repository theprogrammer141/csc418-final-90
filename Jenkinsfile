pipeline {
    agent any
 
    triggers {
        pollSCM('H/2 * * * *')
    }
 
    options {
        disableConcurrentBuilds()
        timestamps()
    }
 
    environment {
        NAME   = 'shopcalc-90'
        PORT   = '8090'
        REG_NO = 'FA23-BSE-090'
    }
 
    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
            }
        }
        stage('Docker Image') {
            steps {
                sh 'docker build -t $NAME:$BUILD_NUMBER .'
            }
        }
        stage('Approve') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    input message: "Deploy build ${env.BUILD_NUMBER}?", ok: 'Deploy'
                }
            }
        }
        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f $NAME || true
                    docker run -d --name $NAME --restart unless-stopped -e REG_NO=$REG_NO -p $PORT:8080 $NAME:$BUILD_NUMBER
                '''
            }
        }
        stage('Smoke Test') {
            steps {
                sh '''
                    for i in $(seq 1 20); do
                        curl -fs http://localhost:$PORT/health && break
                        sleep 2
                    done
                    for pair in "5 22" "10 32"; do
                        set -- $pair
                        got=$(curl -fs "http://localhost:$PORT/score?x=$1")
                        echo "score($1) = $got, expected $2"
                        test "$got" = "$2"
                    done
                '''
            }
        }
    }
 
    post {
        success {
            echo "SUCCESS: build ${env.BUILD_NUMBER} is live on port ${env.PORT}"
        }
        failure {
            echo "FAILURE: build ${env.BUILD_NUMBER} failed, check the stage log"
        }
        aborted {
            echo "ABORTED: approval rejected or timed out, nothing was deployed"
        }
        always {
            sh 'docker image prune -af'
        }
    }
}
