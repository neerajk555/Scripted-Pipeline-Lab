# Visual Lab Steps - Jenkins Scripted Pipeline Exercise

## Complete Lab Flow Diagram

```
┌───────────────────────────────────────────────────────────────────┐
│            JENKINS SCRIPTED PIPELINE LAB EXERCISE                  │
│                     Your First Pipeline                            │
└───────────────────────────────────────────────────────────────────┘

PHASE 1: PREPARATION (On Your Machine)
═════════════════════════════════════════════════════════════════════

    ┌─────────────────────────────────┐
    │  Install Prerequisites           │
    │  ☐ OpenJDK 17                   │
    │  ☐ Maven 3.6.3                  │
    │  ☐ Git                          │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Create GitHub Repository       │
    │  https://github.com/             │
    │  → New Repository                │
    │  → Name: jenkins-scripted-...    │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Clone Repository               │
    │  git clone <URL>                │
    │  cd repository                  │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Add Project Files              │
    │  (All PipelineLab files)        │
    │  Jenkinsfile, pom.xml, src/...  │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Test Locally with Maven        │
    │  mvn clean test                 │
    │  → Should show: BUILD SUCCESS   │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Push to GitHub                 │
    │  git add .                      │
    │  git commit -m "..."            │
    │  git push origin main           │
    └─────────────────────────────────┘


PHASE 2: JENKINS SETUP (On Jenkins Server)
═════════════════════════════════════════════════════════════════════

    ┌─────────────────────────────────┐
    │  Access Jenkins                 │
    │  http://localhost:8080          │
    │  → Login as admin               │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Install Required Plugins       │
    │  Manage Jenkins → Plugins       │
    │  ☐ Git                          │
    │  ☐ GitHub                       │
    │  ☐ Pipeline                     │
    │  ☐ JUnit Plugin                 │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Configure Credentials          │
    │  Manage Jenkins → Credentials   │
    │  ☐ SSH Key OR                   │
    │  ☐ GitHub Personal Token        │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Create New Pipeline Job        │
    │  + New Item                     │
    │  → Name: Calculator-Scripted... │
    │  → Type: Pipeline               │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  Configure Pipeline Source      │
    │  Definition: SCM                │
    │  SCM: Git                       │
    │  URL: Your GitHub URL           │
    │  Credentials: Your credential   │
    │  Branch: */main                 │
    │  Script Path: Jenkinsfile       │
    └─────────────────────────────────┘
              │
              ▼
    ┌─────────────────────────────────┐
    │  (Optional) Setup Webhook       │
    │  GitHub → Settings → Webhooks  │
    │  → Add webhook                  │
    │  → URL: Jenkins + /github-...   │
    └─────────────────────────────────┘


PHASE 3: FIRST BUILD EXECUTION
═════════════════════════════════════════════════════════════════════

    ┌─────────────────────────────────┐
    │  Build Now                      │
    │  Click "Build Now"              │
    │  Watch the execution in Console │
    └─────────────────────────────────┘
              │
              ▼ (Pipeline Executes)
    
    ┌──────────────────────────────────────────────────────┐
    │  PIPELINE STAGES IN ACTION                           │
    ├──────────────────────────────────────────────────────┤
    │                                                      │
    │  [1] Checkout                                        │
    │      └─ Clone from GitHub ✓                          │
    │      └─ Show workspace and job info ✓               │
    │                                                      │
    │  [2] Build                                           │
    │      └─ mvn clean compile ✓                          │
    │      └─ Compile Java source code ✓                  │
    │                                                      │
    │  [3] Test                                            │
    │      └─ mvn test ✓                                  │
    │      └─ Run all 5 unit tests ✓                      │
    │      └─ Publish JUnit results ✓                     │
    │                                                      │
    │  [4] Package                                         │
    │      └─ mvn package -DskipTests ✓                   │
    │      └─ Create JAR file ✓                           │
    │                                                      │
    │  [5] Archive                                         │
    │      └─ Save JAR as artifact ✓                      │
    │      └─ Archive test reports ✓                      │
    │                                                      │
    │  [6] Success                                         │
    │      └─ Pipeline Status: SUCCESS ✓                  │
    │                                                      │
    └──────────────────────────────────────────────────────┘
              │
              ▼
    ┌──────────────────────────────────┐
    │  Review Build Results            │
    │  ☐ Console Output ✓              │
    │  ☐ Test Results ✓                │
    │  ☐ Artifacts ✓                   │
    │  ☐ Stage View ✓                  │
    └──────────────────────────────────┘


PHASE 4: LEARNING & ENHANCEMENT
═════════════════════════════════════════════════════════════════════

    ┌─────────────────────────────────┐
    │  Exercises (Choose One)         │
    │                                 │
    │  🔧 Exercise 1:                 │
    │     Modify Pipeline             │
    │     → Add new stage             │
    │     → Change build timeout      │
    │                                 │
    │  📝 Exercise 2:                 │
    │     Enhance Application         │
    │     → Add new method            │
    │     → Add test cases            │
    │     → Watch automatic build     │
    │                                 │
    │  📊 Exercise 3:                 │
    │     Add Build Artifacts         │
    │     → Code coverage             │
    │     → Site documentation        │
    │                                 │
    │  🔔 Exercise 4:                 │
    │     Add Notifications           │
    │     → Success message           │
    │     → Failure alert             │
    └─────────────────────────────────┘
```

---

## Step-by-Step Reference

### STEP 1: Create GitHub Repository
```
GitHub.com
  ↓
+ New Repository
  ↓
jenkins-scripted-pipeline-lab
  ↓
Create Repository ✓
```

### STEP 2: Clone and Add Files
```
git clone https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git
cd jenkins-scripted-pipeline-lab
Copy all files from PipelineLab folder
  ↓
git add .
git commit -m "Initial commit"
git push origin main ✓
```

### STEP 3: Jenkins Job Creation
```
Jenkins Home
  ↓
+ New Item
  ↓
Name: Calculator-Scripted-Pipeline
Type: Pipeline
  ↓
Pipeline → Definition → SCM
  ↓
SCM: Git
URL: GitHub repository URL
Credentials: Select GitHub credentials
  ↓
Save ✓
```

### STEP 4: First Build
```
Click: Build Now
  ↓
Watch Console Output
  ↓
6 Stages Execute
  ↓
Result: SUCCESS ✓
```

---

## File Organization Chart

```
PipelineLab/
│
├── 📄 Jenkinsfile
│   ├─ Stage: Checkout
│   ├─ Stage: Build
│   ├─ Stage: Test
│   ├─ Stage: Package
│   ├─ Stage: Archive
│   └─ Stage: Success
│
├── 📦 pom.xml
│   ├─ Java 17 configuration
│   ├─ JUnit 4.13.2 dependency
│   └─ Maven plugins
│
├── 📚 Documentation/
│   ├─ README.md (9 parts, complete guide)
│   ├─ QUICKSTART.md (5-minute setup)
│   ├─ GITHUB_SETUP.md (Git/GitHub)
│   ├─ JENKINS_SETUP.md (Jenkins)
│   ├─ PROJECT_SUMMARY.md (Overview)
│   └─ VISUAL_STEPS.md (This file)
│
├── 📝 Configuration/
│   └─ .gitignore (Maven, IDE, OS files)
│
└── 📂 src/
    ├── main/java/com/example/
    │   └── Calculator.java
    │       ├─ add(a, b)
    │       ├─ subtract(a, b)
    │       ├─ multiply(a, b)
    │       └─ divide(a, b)
    │
    └── test/java/com/example/
        └── CalculatorTest.java
            ├─ testAddition()
            ├─ testSubtraction()
            ├─ testMultiplication()
            ├─ testDivision()
            └─ testDivisionByZero()
```

---

## Timeline Estimate

| Phase | Task | Time |
|-------|------|------|
| 1 | Install prerequisites | 15 min |
| 1 | Create GitHub repo | 5 min |
| 1 | Clone & add files | 5 min |
| 1 | Test locally (mvn test) | 3 min |
| 1 | Push to GitHub | 2 min |
| 2 | Jenkins setup & plugins | 10 min |
| 2 | Configure credentials | 5 min |
| 2 | Create job | 5 min |
| 3 | First build | 3 min |
| 3 | Review results | 5 min |
| **TOTAL** | **First Success** | **~60 min** |

---

## Success Indicators

### ✅ Local Testing (Before GitHub)
```bash
$ mvn clean test
[INFO] BUILD SUCCESS ✓
```

### ✅ GitHub Repository
- All files pushed to main branch
- Jenkinsfile visible in repository root
- pom.xml correctly configured

### ✅ Jenkins Configuration
- Pipeline job created
- GitHub credentials configured
- Repository URL correct
- Branch set to */main

### ✅ First Build Success
- All 6 stages complete
- Console shows: "Pipeline Status: SUCCESS ✓"
- Test results: 5/5 passed
- Artifacts available for download

---

## Common Mistakes to Avoid

❌ **Wrong**: Using `master` branch instead of `main`
✅ **Right**: Use `*/main` in Jenkins configuration

❌ **Wrong**: Jenkinsfile in subdirectory
✅ **Right**: Jenkinsfile in repository root

❌ **Wrong**: Java version mismatch (using Java 11 or 8)
✅ **Right**: Use OpenJDK 17 exactly

❌ **Wrong**: Maven version too old (3.5.x)
✅ **Right**: Use Maven 3.6.3 exactly

❌ **Wrong**: GitHub credentials not configured
✅ **Right**: Add SSH or HTTPS credentials before creating job

---

## Visual Pipeline Execution

```
Build #1 - Calculator-Scripted-Pipeline

┌──────────────────────────────────────────────┐
│  ⏱️  Started: 2024-12-03 10:15:00            │
│  🕐 Duration: 45 seconds                     │
│  ✅ Status: SUCCESS                          │
└──────────────────────────────────────────────┘

Stage View:
╭─────────┬──────────┬───────┬─────────┬────────┬────────╮
│Checkout │  Build   │ Test  │ Package │Archive │Success │
│  3 sec  │  12 sec  │15 sec │  10 sec │ 2 sec  │ 1 sec  │
│   ✅    │   ✅     │  ✅   │   ✅    │  ✅    │  ✅    │
╰─────────┴──────────┴───────┴─────────┴────────┴────────╯

Test Results:
┌──────────────────────────┐
│ 5 tests run              │
│ ✅ 5 passed              │
│ ❌ 0 failed              │
│ ⏭️  0 skipped            │
└──────────────────────────┘

Artifacts:
┌──────────────────────────────────┐
│ 📦 scripted-pipeline-lab-1.0.0.jar│
│ 📄 test-results.xml              │
└──────────────────────────────────┘
```

---

## After First Success

### Immediately (Same Day)
1. ✅ Download the JAR artifact
2. ✅ Run it locally: `java -jar *.jar`
3. ✅ Review the 6 stages in console output

### Short Term (This Week)
1. ✅ Modify Calculator.java (add modulo function)
2. ✅ Add corresponding test cases
3. ✅ Push to GitHub
4. ✅ Watch automatic build trigger (if webhook enabled)

### Learning (This Month)
1. ✅ Study Jenkinsfile syntax
2. ✅ Add new stages (code quality, deployment)
3. ✅ Enable email notifications
4. ✅ Explore Declarative Pipelines

---

## Resources Reference

📖 **Full Documentation**: README.md  
⚡ **Quick Setup**: QUICKSTART.md  
🐙 **GitHub Guide**: GITHUB_SETUP.md  
🏗️ **Jenkins Guide**: JENKINS_SETUP.md  
📋 **Project Overview**: PROJECT_SUMMARY.md  
🎨 **Visual Steps**: VISUAL_STEPS.md (This file)  

---

## Contact & Support

If stuck:
1. Check console output for actual error
2. Review JENKINS_SETUP.md Troubleshooting section
3. Check GitHub webhook deliveries for errors
4. Verify prerequisites are installed correctly

---

**Status**: ✅ You have everything needed!

**Next Action**: Upload PipelineLab folder to GitHub and follow these steps.

Good luck! 🚀

