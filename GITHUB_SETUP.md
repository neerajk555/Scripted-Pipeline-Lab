# GitHub Setup Guide for Jenkins Pipeline Lab

## Quick Start

### Step 1: Create GitHub Repository
1. Visit https://github.com/new
2. Repository name: `jenkins-scripted-pipeline-lab`
3. Click "Create repository"

### Step 2: Clone Locally
```bash
git clone https://github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git
cd jenkins-scripted-pipeline-lab
```

### Step 3: Add Project Files
Copy all project files from PipelineLab folder to this repository:
- Jenkinsfile
- pom.xml
- .gitignore
- src/ directory

### Step 4: Push to GitHub
```bash
git add .
git commit -m "Initial commit: Jenkins Scripted Pipeline lab project"
git push -u origin main
```

## Setting Up SSH Authentication

### Generate SSH Key (if you don't have one)
```bash
ssh-keygen -t ed25519 -C "your.email@github.com"
# Press Enter for default location
# Enter passphrase (optional)
```

### Add Public Key to GitHub
1. Copy your public key:
   ```bash
   cat ~/.ssh/id_ed25519.pub
   ```
2. Go to GitHub Settings → SSH and GPG keys
3. Click "New SSH key"
4. Paste the key and save

### Test SSH Connection
```bash
ssh -T git@github.com
# Should respond with: "Hi USERNAME! You've successfully authenticated..."
```

## Using HTTPS with Personal Access Token

### Generate Token
1. GitHub → Settings → Developer settings → Personal access tokens
2. Click "Generate new token"
3. Name: `jenkins-access-token`
4. Select scopes:
   - `repo` (full access to repositories)
   - `admin:repo_hook` (webhook access)
5. Click "Generate token" and copy

### Use in Git
```bash
git clone https://YOUR_USERNAME:YOUR_TOKEN@github.com/YOUR_USERNAME/jenkins-scripted-pipeline-lab.git
```

## GitHub Webhook for Auto-Triggering Jenkins

### Configure Webhook
1. GitHub Repo → Settings → Webhooks
2. Click "Add webhook"
3. **Payload URL**: `http://YOUR_JENKINS_URL:8080/github-webhook/`
4. **Content type**: `application/json`
5. **Which events?**: Select "Just the push event"
6. Click "Add webhook"

### Test Webhook
1. GitHub → Settings → Webhooks
2. Click on your webhook
3. Scroll down and click "Redeliver" on any recent delivery
4. Check Jenkins console for the triggered build

## Repository Structure

After setup, your repository should look like:
```
jenkins-scripted-pipeline-lab/
├── .git/                    # Git directory (auto-created)
├── .gitignore              # Files to ignore in version control
├── Jenkinsfile             # Jenkins Pipeline definition
├── pom.xml                 # Maven build file
├── README.md               # Main documentation
├── GITHUB_SETUP.md         # This file
├── JENKINS_SETUP.md        # Jenkins configuration
└── src/
    ├── main/
    │   └── java/com/example/Calculator.java
    └── test/
        └── java/com/example/CalculatorTest.java
```

## Useful Git Commands

```bash
# View repository status
git status

# See recent commits
git log --oneline

# Create a new branch for feature development
git checkout -b feature/add-new-function
git add .
git commit -m "Add new feature"
git push -u origin feature/add-new-function

# Switch back to main
git checkout main

# Update local repository from GitHub
git pull origin main

# View remote URLs
git remote -v

# Add new remote
git remote add upstream https://github.com/ORIGINAL_OWNER/REPO.git
```

## Troubleshooting

### Permission Denied when pushing
**Problem**: `Permission denied (publickey)`
- Ensure SSH key is added to GitHub
- Check key permissions: `ls -la ~/.ssh/`
- Try: `ssh-add ~/.ssh/id_ed25519`

### Repository not found
**Problem**: `Repository not found`
- Check username in URL matches your GitHub username
- Verify repository visibility (public/private)
- Check credentials are correct

### Webhook not triggering Jenkins
**Problem**: Builds don't start when pushing
- Verify webhook URL is correct
- Check GitHub webhook deliveries for errors
- Ensure Jenkins is accessible from GitHub
- Review Jenkins GitHub plugin logs

### Authentication issues
**Problem**: Can't clone or push
- Clear Git credentials: `git credential reject`
- Update SSH key in GitHub
- Generate new personal access token

## Best Practices

1. **Always pull before pushing**
   ```bash
   git pull origin main
   git push origin main
   ```

2. **Use meaningful commit messages**
   ```bash
   git commit -m "Add division method to Calculator"
   ```

3. **Keep sensitive data out of repository**
   - Never commit passwords or tokens
   - Use environment variables in Jenkins

4. **Use branches for features**
   ```bash
   git checkout -b feature/new-feature
   # Make changes
   git push -u origin feature/new-feature
   ```

5. **Review changes before committing**
   ```bash
   git diff
   git add <specific-files>
   git commit -m "Specific change description"
   ```

---

For more details, see README.md or visit the [GitHub documentation](https://docs.github.com/)
