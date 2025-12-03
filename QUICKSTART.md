# Quick Start Guide - Jenkins Scripted Pipeline Lab

## 5-Minute Quick Start

### Step 1: Clone the Repository (2 minutes)
```bash
# Clone to your machine
git clone https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git
cd jenkins-scripted-pipeline-lab

# Verify all files are present
ls -la
```

### Step 2: Test Locally (1 minute)
```bash
# Verify Maven works
mvn clean test

# You should see: BUILD SUCCESS
```

### Step 3: Push to GitHub
```bash
git add .
git commit -m "Initial commit"
git push origin main
```

### Step 4: Configure Jenkins (2+ minutes)
1. Go to `http://localhost:8080`
2. Click **+ New Item**
3. Name: `Calculator-Scripted-Pipeline`
4. Select: **Pipeline**
5. Under Pipeline section:
   - Definition: **Pipeline script from SCM**
   - SCM: **Git**
   - Repository URL: Your GitHub HTTPS or SSH URL
   - Credentials: Select your GitHub credentials
   - Branch: `*/main`
6. Click **Save**

### Step 5: Run Your First Build
```
Click "Build Now" → Watch the console output
```

---

## File Reference

| File | Purpose |
|------|---------|
| `Jenkinsfile` | **Pipeline definition** - The core of your automation |
| `pom.xml` | Maven build configuration |
| `src/main/java/.../Calculator.java` | Application logic |
| `src/test/java/.../CalculatorTest.java` | Unit tests |
| `README.md` | **Full documentation** - Start here |
| `GITHUB_SETUP.md` | GitHub configuration details |
| `JENKINS_SETUP.md` | Jenkins installation & setup |
| `.gitignore` | Files to exclude from Git |

---

## Common Commands

### Git Commands
```bash
# Clone repository
git clone <URL>

# Check status
git status

# Commit changes
git add .
git commit -m "Your message"

# Push to GitHub
git push origin main

# Pull latest changes
git pull origin main
```

### Maven Commands
```bash
# Compile
mvn clean compile

# Run tests
mvn test

# Build JAR
mvn package

# Run application
java -jar target/scripted-pipeline-lab-1.0.0.jar
```

---

## Understanding the Pipeline Flow

```
┌─────────────────────────────────────────┐
│         Jenkins Scripted Pipeline       │
├─────────────────────────────────────────┤
│ Stage 1: Checkout                       │
│ └─ Clone repository from GitHub          │
├─────────────────────────────────────────┤
│ Stage 2: Build                          │
│ └─ mvn clean compile                     │
├─────────────────────────────────────────┤
│ Stage 3: Test                           │
│ └─ mvn test                             │
│ └─ Publish test results                 │
├─────────────────────────────────────────┤
│ Stage 4: Package                        │
│ └─ mvn package                          │
├─────────────────────────────────────────┤
│ Stage 5: Archive                        │
│ └─ Save JAR file as artifact            │
├─────────────────────────────────────────┤
│ Result: ✓ SUCCESS                       │
└─────────────────────────────────────────┘
```

---

## Troubleshooting Checklist

- [ ] Verified `mvn clean test` passes locally
- [ ] Pushed all files to GitHub
- [ ] Created GitHub credentials in Jenkins
- [ ] Verified Git URL is correct
- [ ] Checked branch name is correct (`main` or `master`)
- [ ] Confirmed Jenkinsfile exists in repository root
- [ ] Reviewed build console for actual error messages

---

## Next Steps

1. **Run your first build** - Get comfortable with the console output
2. **Modify the application** - Edit Calculator.java and watch the pipeline
3. **Add new tests** - Enhance CalculatorTest.java
4. **Customize the pipeline** - Edit Jenkinsfile to add new stages
5. **Enable auto-trigger** - Setup GitHub webhook for automatic builds

---

## Important Notes for Ubuntu Users

- **Java 17**: Already configured in pom.xml
- **Maven 3.6.3**: Install version exactly as shown in README.md
- **Git**: Standard Ubuntu git works fine
- **Paths**: Use forward slashes in Git URLs

---

## Quick Troubleshooting

### Build fails with "Maven not found"
```bash
# Verify Maven is installed
mvn -version

# If not, install Maven 3.6.3 as per README.md
```

### Build fails with "Java not found"
```bash
# Verify Java 17 is installed
java -version

# Should show: openjdk 17.x.x
```

### Pipeline hangs
```bash
# Add timeout to Jenkinsfile:
# timeout(time: 10, unit: 'MINUTES') {
```

### GitHub webhook not working
```
Check: GitHub Settings → Webhooks → Recent Deliveries
Look for red ✗ and click for error details
```

---

## Resources

- **Full README**: See `README.md` for complete documentation
- **GitHub Help**: `GITHUB_SETUP.md` for Git and GitHub configuration
- **Jenkins Help**: `JENKINS_SETUP.md` for Jenkins-specific setup
- **Pipeline Syntax**: https://www.jenkins.io/doc/book/pipeline/syntax/

---

**Status**: ✓ Project Created and Ready to Upload to GitHub

**Next Action**: 
1. Upload the PipelineLab folder to your GitHub repository
2. Follow the Quick Start steps above
3. Run your first Jenkins build!

Good luck! 🚀

