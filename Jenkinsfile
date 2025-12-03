// Jenkins Scripted Pipeline for Calculator Application
// This is a learning example for understanding Jenkins Scripted Pipelines

node {
    def workspace = pwd()
    def buildNumber = env.BUILD_NUMBER
    def jobName = env.JOB_NAME
    
    try {
        // Stage 1: Checkout
        stage('Checkout') {
            echo "========== Stage: Checkout =========="
            echo "Job: ${jobName}"
            echo "Build Number: ${buildNumber}"
            echo "Workspace: ${workspace}"
            
            checkout scm
            
            echo "Repository checked out successfully"
        }
        
        // Stage 2: Build
        stage('Build') {
            echo "========== Stage: Build =========="
            echo "Compiling Java source code using Maven..."
            
            // Using Maven to compile the project
            sh 'mvn clean compile'
            
            echo "Build completed successfully"
        }
        
        // Stage 3: Test
        stage('Test') {
            echo "========== Stage: Test =========="
            echo "Running unit tests..."
            
            // Run unit tests
            sh 'mvn test'
            
            // Publish test results
            junit testResults: 'target/surefire-reports/*.xml', 
                  allowEmptyResults: false
            
            echo "Unit tests passed successfully"
        }
        
        // Stage 4: Package
        stage('Package') {
            echo "========== Stage: Package =========="
            echo "Creating JAR package..."
            
            sh 'mvn package -DskipTests'
            
            echo "JAR package created successfully"
        }
        
        // Stage 5: Archive
        stage('Archive') {
            echo "========== Stage: Archive =========="
            echo "Archiving build artifacts..."
            
            // Archive the JAR file
            archiveArtifacts artifacts: 'target/*.jar', 
                             fingerprint: true,
                             allowEmptyArchive: false
            
            // Archive test reports
            archiveArtifacts artifacts: 'target/surefire-reports/**', 
                             allowEmptyArchive: true
            
            echo "Artifacts archived successfully"
        }
        
        // Final Success Message
        stage('Success') {
            echo "========== Pipeline Execution Complete =========="
            echo "Pipeline Status: SUCCESS ✓"
            echo "Build Number: ${buildNumber}"
            echo "Duration: ${currentBuild.durationString}"
        }
        
    } catch (Exception e) {
        // Error Handling
        echo "========== Pipeline Execution Failed =========="
        echo "Error: ${e.getMessage()}"
        echo "Build Status: FAILURE ✗"
        
        currentBuild.result = 'FAILURE'
        
        // You can add email notifications here
        // emailext(
        //     subject: "Build Failed: ${jobName} #${buildNumber}",
        //     body: "Pipeline failed with error: ${e.getMessage()}",
        //     to: "your-email@example.com"
        // )
        
        throw e
    } finally {
        echo "========== Cleanup =========="
        echo "Pipeline execution finished"
        echo "Check console output above for details"
    }
}
