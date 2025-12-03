# Jenkins Scripted Pipeline Lab Exercise - Your First Pipeline with GitHub

> **📁 Setup Guides Location**: Detailed setup guides are located in the parent folder `SETUP_GUIDES/` including:
> - Quick Start Guide (5 minutes)
> - GitHub Setup Guide
> - Jenkins Setup Guide
> - Visual Step-by-Step Diagrams
> 
> This README contains the complete lab exercise and reference material.

## Overview

This lab teaches you how to create and run a **Jenkins Scripted Pipeline** using GitHub as the source control repository. You'll learn the fundamentals of Jenkins automation by building and testing a simple Java application through a complete CI/CD pipeline.

### What You'll Learn
- Setting up a GitHub repository
- Configuring Jenkins to work with GitHub
- Creating a Scripted Pipeline (not Declarative)
- Understanding Pipeline stages and execution flow
- Viewing build logs and artifacts
- Hands-on CI/CD automation

---

## Prerequisites

### Required Software (On Ubuntu)
- **OpenJDK 17** - For compiling Java applications
- **Maven 3.6.3** - For building Maven projects
- **Git** - For version control
- **Jenkins** - CI/CD server (can be local or remote)
- **GitHub Account** - For hosting the repository

### Installation on Ubuntu

#### 1. Install OpenJDK 17
```bash
sudo apt-get update
sudo apt-get install -y openjdk-17-jdk

# Verify installation
java -version
```

#### 2. Install Maven 3.6.3
```bash
# Download Maven
cd /tmp
wget https://archive.apache.org/dist/maven/maven-3/3.6.3/binaries/apache-maven-3.6.3-bin.tar.gz

# Extract
tar -xzf apache-maven-3.6.3-bin.tar.gz
sudo mv apache-maven-3.6.3 /opt/maven

# Set environment variables
echo 'export M2_HOME=/opt/maven' >> ~/.bashrc
echo 'export PATH=$M2_HOME/bin:$PATH' >> ~/.bashrc
source ~/.bashrc

# Verify installation
mvn -version
```

#### 3. Install Git
```bash
sudo apt-get install -y git

# Configure Git
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

#### 4. Install Jenkins (Optional - if not already installed)
```bash
# For Ubuntu 20.04 and later
curl -fsSL https://pkg.jenkins.io/debian-stable/jenkins.io.key | sudo tee /usr/share/keyrings/jenkins-keyring.asc > /dev/null
echo deb [signed-by=/usr/share/keyrings/jenkins-keyring.asc] https://pkg.jenkins.io/debian-stable binary/ | sudo tee /etc/apt/sources.list.d/jenkins.list > /dev/null
sudo apt-get update
sudo apt-get install -y jenkins

# Start Jenkins
sudo systemctl start jenkins
sudo systemctl enable jenkins

# Get initial admin password
sudo cat /var/lib/jenkins/secrets/initialAdminPassword
```

---

## Part 1: GitHub Repository Setup

### Step 1.1: Create a GitHub Repository

1. Go to [GitHub.com](https://github.com) and log in to your account
2. Click on the **"+"** icon in the top-right corner
3. Select **"New repository"**
4. Configure the repository:
   - **Repository name**: `jenkins-scripted-pipeline-lab`
   - **Description**: Jenkins Scripted Pipeline Learning Exercise
   - **Visibility**: Public (or Private if you prefer)
   - **Initialize with**: Check "Add a README file" (optional)
5. Click **"Create repository"**

### Step 1.2: Clone the Repository Locally

```bash
git clone https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git
cd jenkins-scripted-pipeline-lab
```

### Step 1.3: Add Project Files to Repository

The following project structure should be in your repository:

```
.
├── Jenkinsfile                          # Jenkins Scripted Pipeline definition
├── pom.xml                              # Maven configuration
├── .gitignore                           # Git ignore rules
├── README.md                            # Project documentation
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── example/
    │               └── Calculator.java   # Main application
    └── test/
        └── java/
            └── com/
                └── example/
                    └── CalculatorTest.java  # Unit tests
```

### Step 1.4: Push Files to GitHub

```bash
# Add all files
git add .

# Commit with a message
git commit -m "Initial commit: Add Jenkins Scripted Pipeline lab project"

# Push to GitHub
git push -u origin main
```

Verify your files are on GitHub by refreshing the repository page.

---

## Part 2: Jenkins Configuration and Setup

### Step 2.1: Access Jenkins

1. Open your browser and go to: `http://localhost:8080` (or your Jenkins server)
2. Log in with your Jenkins credentials (admin user)

### Step 2.2: Install Required Plugins

1. Go to **Manage Jenkins** → **Manage Plugins**
2. Go to the **"Available"** tab
3. Search for and install these plugins:
   - **GitHub** (GitHub plugin)
   - **Git** (Git plugin - usually pre-installed)
   - **Pipeline** (Pipeline plugin - usually pre-installed)
   - **JUnit Plugin** (for test reporting)
4. Restart Jenkins after installation

### Step 2.3: Configure Git and GitHub Credentials

#### Option A: Using SSH (Recommended)
1. Generate SSH key on your local machine:
   ```bash
   ssh-keygen -t ed25519 -C "your.email@github.com"
   # Save to: /home/ubuntu/.ssh/id_ed25519
   ```

2. Add SSH key to GitHub:
   - Go to GitHub Settings → SSH and GPG keys
   - Click "New SSH key"
   - Paste your public key from: `cat ~/.ssh/id_ed25519.pub`

3. In Jenkins, go to **Manage Jenkins** → **Manage Credentials**
4. Click **System** → **Global credentials** → **Add Credentials**
5. Choose **SSH Username with private key**
6. Username: `git`
7. Private Key: Paste contents of `~/.ssh/id_ed25519`
8. Click **Create**

#### Option B: Using HTTPS with Personal Access Token
1. Go to GitHub Settings → Developer settings → Personal access tokens
2. Click "Generate new token"
3. Name: `jenkins-token`
4. Select scopes: `repo` and `admin:repo_hook`
5. Click "Generate token" and copy it

6. In Jenkins, go to **Manage Jenkins** → **Manage Credentials**
7. Click **System** → **Global credentials** → **Add Credentials**
8. Choose **Username with password**
9. Username: Your GitHub username
10. Password: Paste your personal access token
11. Click **Create**

---

## Part 3: Create a Scripted Pipeline Job

### Step 3.1: Create a New Jenkins Job

1. From Jenkins home page, click **"+ New Item"**
2. Enter job name: `Calculator-Scripted-Pipeline`
3. Choose **Pipeline** job type
4. Click **OK**

### Step 3.2: Configure Pipeline Source

1. Scroll down to the **Pipeline** section
2. For **Definition**, select: **"Pipeline script from SCM"**
3. For **SCM**, select: **Git**

### Step 3.3: Configure Git Repository

Fill in the Git configuration:
- **Repository URL**: `https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git`
  - Replace `YOUR_USERNAME` with your GitHub username
- **Credentials**: Select the credentials you created in Step 2.3
- **Branches to build**: `*/main` (or your default branch)
- **Script Path**: `Jenkinsfile` (default)

### Step 3.4: Build Triggers (Optional)

To automatically trigger the pipeline when you push to GitHub:

1. Check **"GitHub hook trigger for GITScm polling"**
2. In your GitHub repository:
   - Go to **Settings** → **Webhooks**
   - Click **Add webhook**
   - **Payload URL**: `http://YOUR_JENKINS_URL/github-webhook/`
   - **Content type**: `application/json`
   - **Which events**: Select "Just the push event"
   - Click **Add webhook**

### Step 3.5: Save the Job

Click **Save** at the bottom of the page.

---

## Part 4: Understanding the Scripted Pipeline

The `Jenkinsfile` in this project demonstrates a Scripted Pipeline with the following stages:

### Pipeline Structure

```groovy
node {
    // Code runs on Jenkins agent/node
    
    stage('Checkout') {
        // Clones the Git repository
    }
    
    stage('Build') {
        // Compiles Java source code with Maven
        sh 'mvn clean compile'
    }
    
    stage('Test') {
        // Runs unit tests
        sh 'mvn test'
        // Publishes test results
        junit testResults: 'target/surefire-reports/*.xml'
    }
    
    stage('Package') {
        // Creates JAR artifact
        sh 'mvn package -DskipTests'
    }
    
    stage('Archive') {
        // Archives build artifacts
        archiveArtifacts artifacts: 'target/*.jar'
    }
}
```

### Key Concepts

| Concept | Description |
|---------|------------|
| **node** | Represents a Jenkins agent where the job runs |
| **stage** | Logical grouping of steps for organization and visualization |
| **sh** | Executes a shell command |
| **echo** | Prints output to console |
| **try/catch/finally** | Error handling in the pipeline |
| **currentBuild** | Object representing current build information |

---

## Part 5: Run Your First Pipeline

### Step 5.1: Trigger the Pipeline

1. Go to your Jenkins job: `Calculator-Scripted-Pipeline`
2. Click **"Build Now"** button
3. Watch the build in real-time

### Step 5.2: View Build Logs

1. Click on the build number (e.g., `#1`)
2. Click **"Console Output"**
3. Review the execution logs:
   - Stage execution order
   - Command outputs
   - Test results
   - Artifact archiving

### Step 5.3: View Build Artifacts

1. From the build page, click **"Artifacts"**
2. Download the JAR file: `scripted-pipeline-lab-1.0.0.jar`
3. You can run it locally:
   ```bash
   java -jar scripted-pipeline-lab-1.0.0.jar
   ```

---

## Part 6: Troubleshooting Common Issues

### Issue: Pipeline can't find Maven
**Solution**: Ensure Maven is installed and in PATH on the Jenkins agent
```bash
# On Jenkins server
mvn -version
```

### Issue: Git clone fails with authentication error
**Solution**: Verify credentials in Jenkins
1. Go to Manage Jenkins → Manage Credentials
2. Check that credentials are correctly configured
3. Test SSH connection: `ssh -T git@github.com`

### Issue: Tests fail locally but pass in Jenkins
**Solution**: Check Java versions match
```bash
# Local machine
java -version

# Should match Jenkins configuration
```

### Issue: GitHub webhook not triggering builds
**Solution**: Verify webhook configuration
1. GitHub Repo → Settings → Webhooks
2. Check for failed deliveries (red ✗)
3. Review payload to ensure it's correct

---

## Part 7: Exercises and Enhancements

### Exercise 1: Modify the Pipeline
Edit the `Jenkinsfile` to:
- Add a new stage called **"Code Quality"** that runs `mvn checkstyle:check`
- Add email notifications on build failure
- Add build timeout: `timeout(time: 10, unit: 'MINUTES')`

### Exercise 2: Enhance the Application
Modify `Calculator.java` to:
- Add a `modulo(int a, int b)` method
- Add corresponding test cases in `CalculatorTest.java`
- Push changes and watch the pipeline automatically build

### Exercise 3: Add Build Artifacts
Enhance the Jenkinsfile to:
- Generate a code coverage report using JaCoCo
- Create a site documentation with Maven
- Archive multiple artifact types

### Exercise 4: Pipeline Notifications
Add to the Jenkinsfile:
```groovy
post {
    always {
        echo 'Pipeline finished'
    }
    success {
        echo 'Pipeline succeeded!'
    }
    failure {
        echo 'Pipeline failed!'
    }
}
```

---

## Part 8: Production Best Practices

When using Jenkins Scripted Pipelines in production:

1. **Use Declarative Pipeline** (newer approach) for simpler workflows
2. **Implement proper error handling** and notifications
3. **Secure credentials** - never hardcode passwords or tokens
4. **Use Jenkins shared libraries** for reusable pipeline code
5. **Implement proper logging** and monitoring
6. **Version control the Jenkinsfile** along with source code
7. **Test pipelines in a development Jenkins instance** first
8. **Document all custom pipeline steps** for team members

---

## Part 9: Next Steps

After completing this lab:

1. **Learn Declarative Pipelines** - Simpler syntax for most use cases
2. **Explore Blue Ocean** - Modern Jenkins UI for pipeline visualization
3. **Integrate with SonarQube** - Add code quality analysis
4. **Deploy applications** - Add deployment stages to your pipeline
5. **Use Jenkins Shared Libraries** - Reuse pipeline code across jobs

---

## Useful Resources

- [Jenkins Official Documentation](https://www.jenkins.io/doc/)
- [Scripted Pipeline Syntax](https://www.jenkins.io/doc/book/pipeline/syntax/)
- [GitHub Integration Guide](https://docs.github.com/en/developers/webhooks-and-events/webhooks)
- [Maven Documentation](https://maven.apache.org/guides/getting-started/)
- [JUnit Documentation](https://junit.org/junit4/)

---

## Support

If you encounter issues:

1. Check Jenkins logs: `/var/log/jenkins/jenkins.log`
2. Review build console output for error details
3. Verify all prerequisites are installed correctly
4. Check GitHub webhook deliveries for errors
5. Review Jenkins plugin versions for compatibility

---

## Project Structure Reference

```
jenkins-scripted-pipeline-lab/
├── Jenkinsfile                           # Pipeline definition
├── pom.xml                               # Maven build configuration
├── .gitignore                            # Git ignore file
├── README.md                             # This file
├── GITHUB_SETUP.md                       # GitHub specific instructions
├── JENKINS_SETUP.md                      # Jenkins configuration guide
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── example/
    │               └── Calculator.java    # Application logic
    └── test/
        └── java/
            └── com/
                └── example/
                    └── CalculatorTest.java # Unit tests
```

---

**Lab Created**: December 2024  
**Version**: 1.0.0  
**Author**: Jenkins Training Team  
**License**: MIT

---

Happy Learning! 🚀
