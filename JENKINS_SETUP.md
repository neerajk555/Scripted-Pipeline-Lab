# Jenkins Setup and Configuration Guide

## Jenkins Installation

### On Ubuntu 20.04 / 22.04

#### Prerequisites
- Java (OpenJDK 17 recommended)
- At least 2GB RAM
- At least 10GB disk space

#### Installation Steps

```bash
# 1. Update package manager
sudo apt-get update

# 2. Add Jenkins repository key
curl -fsSL https://pkg.jenkins.io/debian-stable/jenkins.io.key | sudo tee /usr/share/keyrings/jenkins-keyring.asc > /dev/null

# 3. Add Jenkins repository
echo deb [signed-by=/usr/share/keyrings/jenkins-keyring.asc] https://pkg.jenkins.io/debian-stable binary/ | sudo tee /etc/apt/sources.list.d/jenkins.list > /dev/null

# 4. Update again
sudo apt-get update

# 5. Install Jenkins
sudo apt-get install -y jenkins

# 6. Start Jenkins service
sudo systemctl start jenkins

# 7. Enable Jenkins on boot
sudo systemctl enable jenkins

# 8. Check status
sudo systemctl status jenkins
```

#### Accessing Jenkins

1. Open browser: `http://localhost:8080`
2. Get initial admin password:
   ```bash
   sudo cat /var/lib/jenkins/secrets/initialAdminPassword
   ```
3. Paste the password in the browser
4. Choose "Install suggested plugins"
5. Create first admin user
6. Save and continue

---

## Required Plugins Installation

### Via Jenkins UI

1. **Manage Jenkins** (top-left menu)
2. **Manage Plugins**
3. **Available** tab
4. Search and install:

#### Essential Plugins
| Plugin | Purpose |
|--------|---------|
| **Git** | Git repository integration |
| **GitHub** | GitHub integration |
| **Pipeline** | Jenkins Pipeline support |
| **Pipeline: Stage View** | Pipeline visualization |

#### Testing & Reporting Plugins
| Plugin | Purpose |
|--------|---------|
| **JUnit Plugin** | JUnit test results |
| **Cobertura Plugin** | Code coverage reports (optional) |
| **Email Extension** | Email notifications (optional) |

#### Installation Steps
```
1. Click "Available" tab
2. In filter box, type plugin name
3. Check the checkbox
4. Click "Install without restart" or "Download now and install after restart"
5. Wait for installation to complete
```

### Install via Jenkins CLI

```bash
# Access Jenkins CLI
java -jar jenkins-cli.jar -s http://localhost:8080 install-plugin git github pipeline cobertura

# Restart Jenkins
java -jar jenkins-cli.jar -s http://localhost:8080 restart
```

---

## Configuring Git and GitHub Integration

### Step 1: System Configuration

1. **Manage Jenkins** → **Configure System**
2. Scroll to **Git** section:
   - **Name**: Git
   - **Path to Git executable**: `/usr/bin/git`
3. Scroll to **GitHub** section:
   - Leave defaults or customize API endpoint
4. Click **Save**

### Step 2: Configure Credentials

#### Option A: SSH Credentials (Recommended)

**Generate SSH Key (if needed)**:
```bash
# Run on your local machine where Jenkins will clone from
ssh-keygen -t ed25519 -C "jenkins@example.com"
# Save as: /home/ubuntu/.ssh/id_jenkins
```

**Add SSH Key to GitHub**:
1. Copy public key:
   ```bash
   cat ~/.ssh/id_jenkins.pub
   ```
2. GitHub → Settings → SSH and GPG keys
3. Click "New SSH key"
4. Paste the key, name it "Jenkins Server"
5. Click "Add SSH key"

**Add to Jenkins**:
1. **Manage Jenkins** → **Manage Credentials**
2. Click **System** on the left
3. Click **Global credentials (unrestricted)**
4. Click **+ Add Credentials**
5. **Kind**: SSH Username with private key
6. **Username**: `git`
7. **Private Key**: Select "Enter directly"
8. Paste contents of `~/.ssh/id_jenkins` (private key)
9. Leave passphrase empty (or enter if you set one)
10. **ID**: `github-ssh-key`
11. **Description**: GitHub SSH Key
12. Click **Create**

#### Option B: HTTPS with Personal Access Token

**Generate GitHub Token**:
1. GitHub → Settings → Developer settings → Personal access tokens
2. Click "Tokens (classic)"
3. Click "Generate new token"
4. **Note**: `Jenkins Token`
5. **Expiration**: 90 days (or your preference)
6. **Select scopes**:
   - ✓ repo (full control of repositories)
   - ✓ admin:repo_hook (write access to hooks)
7. Click "Generate token"
8. **Copy the token** (you won't see it again)

**Add to Jenkins**:
1. **Manage Jenkins** → **Manage Credentials**
2. Click **System** on the left
3. Click **Global credentials (unrestricted)**
4. Click **+ Add Credentials**
5. **Kind**: Username with password
6. **Username**: Your GitHub username
7. **Password**: Paste the token
8. **ID**: `github-https-token`
9. **Description**: GitHub HTTPS Token
10. Click **Create**

---

## Create Your First Pipeline Job

### Step 1: Create New Job

1. Jenkins home page
2. Click **+ New Item**
3. **Item name**: `Calculator-Scripted-Pipeline`
4. Select **Pipeline** (not Freestyle)
5. Click **OK**

### Step 2: Configure Pipeline Source

1. Scroll to **Pipeline** section
2. **Definition**: Select "Pipeline script from SCM"
3. **SCM**: Select "Git"

### Step 3: Configure Repository

1. **Repository URL**:
   - SSH: `git@github.com:YOUR_USERNAME/jenkins-scripted-pipeline-lab.git`
   - HTTPS: `https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git`
2. **Credentials**: Select the credentials you created
3. **Branches to build**: `*/main`
4. **Script Path**: `Jenkinsfile` (default)

### Step 4: Build Triggers (Optional but Recommended)

To automatically build on GitHub push:

1. Check **"GitHub hook trigger for GITScm polling"**
2. Save the job

### Step 5: Configure GitHub Webhook

1. Go to your GitHub repository
2. **Settings** → **Webhooks**
3. Click **Add webhook**
4. **Payload URL**: `http://YOUR_JENKINS_DOMAIN:8080/github-webhook/`
   - Replace `YOUR_JENKINS_DOMAIN` with your actual Jenkins URL
5. **Content type**: `application/json`
6. **Which events?**: Just the push event
7. **Active**: Checked
8. Click **Add webhook**

### Step 6: Test Connection

1. Go back to Jenkins job
2. Click **Test connection** (if available) or just run manually first
3. Click **Build Now**
4. Watch the build in real-time

---

## Understanding the Console Output

### Successful Build Output Example

```
Started by user admin
[Pipeline] Start of Pipeline
[Pipeline] node
Running on Jenkins in /var/lib/jenkins/workspace/Calculator-Scripted-Pipeline
[Pipeline] {
[Pipeline] stage
[Pipeline] { (Checkout)
[Pipeline] echo
========== Stage: Checkout ==========
[Pipeline] checkout
 > git init /var/lib/jenkins/workspace/Calculator-Scripted-Pipeline
 > git fetch git@github.com:username/jenkins-scripted-pipeline-lab.git +refs/heads/main:refs/remotes/origin/main
Fetching upstream changes
[Pipeline] echo
Repository checked out successfully
[Pipeline] }
[Pipeline] stage
[Pipeline] { (Build)
========== Stage: Build ==========
[Pipeline] sh
 > mvn clean compile
... Maven output ...
[Pipeline] }
[Pipeline] stage
[Pipeline] { (Test)
========== Stage: Test ==========
[Pipeline] sh
 > mvn test
... Test output ...
[Pipeline] junit
Recording test results
[Pipeline] }
[Pipeline] stage
[Pipeline] { (Package)
========== Stage: Package ==========
[Pipeline] sh
 > mvn package -DskipTests
... Build output ...
[Pipeline] }
[Pipeline] stage
[Pipeline] { (Archive)
========== Stage: Archive ==========
[Pipeline] archiveArtifacts
Archiving artifacts
[Pipeline] }
[Pipeline] }
[Pipeline] End of Pipeline
Finished: SUCCESS
```

---

## Common Configuration Issues

### Issue 1: "Java not found"
**Solution**:
```bash
# Check Java installation
java -version

# If not found, install:
sudo apt-get install -y openjdk-17-jdk

# Set JAVA_HOME in Jenkins (Manage Jenkins → Configure System)
```

### Issue 2: "Maven command not found"
**Solution**:
```bash
# Verify Maven installation
mvn -version

# If not found, install Maven 3.6.3:
cd /tmp
wget https://archive.apache.org/dist/maven/maven-3/3.6.3/binaries/apache-maven-3.6.3-bin.tar.gz
tar -xzf apache-maven-3.6.3-bin.tar.gz
sudo mv apache-maven-3.6.3 /opt/maven

# Add to PATH in Jenkins (Manage Jenkins → Configure System)
# Or in build job (Use withEnv step)
```

### Issue 3: "Permission denied" for Git
**Solution**:
```bash
# Check SSH key permissions
ls -la ~/.ssh/
# Should be 700 for directory, 600 for private key

# Fix permissions
chmod 700 ~/.ssh
chmod 600 ~/.ssh/id_jenkins

# Test connection
ssh -T git@github.com
```

### Issue 4: GitHub webhook not triggering
**Solution**:
1. GitHub Repo → Settings → Webhooks
2. Click your webhook
3. Check "Recent Deliveries" section
4. Look for failed deliveries (red ✗)
5. Click on failed delivery to see error details
6. Common causes:
   - Incorrect Jenkins URL
   - Jenkins not accessible from GitHub
   - Incorrect plugin installation

---

## Pipeline Job Monitoring

### View Build Details

1. Click on a build number (e.g., #1)
2. Review:
   - **Console Output**: Full execution logs
   - **Artifacts**: Download build outputs (JAR, etc.)
   - **Test Result**: Unit test summary
   - **Stage View**: Visual pipeline execution (if plugin installed)

### View Artifacts

1. From build page: **Artifacts** section
2. Download the JAR file:
   ```bash
   java -jar scripted-pipeline-lab-1.0.0.jar
   ```

### View Test Results

1. From build page: **Test Result** section
2. See:
   - Total tests run
   - Pass/fail counts
   - Failed test details
   - Test execution time

---

## Useful Jenkins CLI Commands

```bash
# Get Jenkins URL and port
java -jar jenkins-cli.jar -s http://localhost:8080 help

# List all jobs
java -jar jenkins-cli.jar -s http://localhost:8080 list-jobs

# Trigger a job
java -jar jenkins-cli.jar -s http://localhost:8080 build "Calculator-Scripted-Pipeline"

# Get job status
java -jar jenkins-cli.jar -s http://localhost:8080 get-job "Calculator-Scripted-Pipeline"
```

---

## Securing Jenkins

### Basic Security Setup

1. **Manage Jenkins** → **Security**
2. **Security Realm**: Select "Jenkins' own user database"
3. Check "Allow users to sign up"
4. **Authorization**: Select "Logged-in users can do anything"
5. **Save**

### HTTPS Configuration

For production, enable HTTPS:
1. Generate SSL certificate
2. Configure in Jenkins startup parameters
3. Or use reverse proxy (nginx, Apache)

### Credential Management Best Practices

1. Never commit passwords to Git
2. Use Jenkins credentials store
3. Use personal access tokens instead of passwords
4. Rotate credentials regularly
5. Use SSH keys for better security

---

## Troubleshooting Tips

### Check Jenkins Logs
```bash
# View live logs
sudo journalctl -u jenkins -f

# Or check log file
sudo tail -f /var/log/jenkins/jenkins.log
```

### Restart Jenkins
```bash
sudo systemctl restart jenkins
```

### Reset Jenkins Configuration
```bash
# Backup current configuration
sudo cp -r /var/lib/jenkins /var/lib/jenkins.backup

# Then reset specific settings as needed
```

---

## Next Steps

1. **Create additional jobs** using the same pattern
2. **Implement shared libraries** for reusable pipeline code
3. **Add email notifications** for build results
4. **Integrate with SonarQube** for code quality
5. **Setup deployment stages** for production releases
6. **Monitor pipeline performance** and optimize

---

For more information, visit:
- [Jenkins Documentation](https://www.jenkins.io/doc/)
- [Jenkins Pipeline Syntax](https://www.jenkins.io/doc/book/pipeline/)
- [GitHub Integration](https://docs.github.com/en/developers/webhooks-and-events)

