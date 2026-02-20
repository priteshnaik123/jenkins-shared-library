def call() {
    stage('Build using Shared Library') {
        echo "running maven build from shared library..."
        sh "mvn clean package"
    }
}
