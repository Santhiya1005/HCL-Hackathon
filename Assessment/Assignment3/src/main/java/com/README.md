# Student Record Application – Git Assignment

## Project Description
A simple Java-based Student Record Application created to demonstrate Git and GitHub operations.

## Technologies Used
- Java
- Maven
- Git
- GitHub

## 1. Create a Git Repository and README

```bash
git init
git branch -M main
git add .
git commit -m "Initial commit with README"
```

## 2. Create a Feature Branch and Merge

```bash
git checkout -b feature/add-student-count
git add .
git commit -m "Added student count feature"
git checkout main
git merge feature/add-student-count
```

## 3. Create and Resolve a Merge Conflict

Create the first branch:

```bash
git checkout -b branch-one
```

Modify README.md and commit:

```bash
git add README.md
git commit -m "Updated README in branch one"
```

Create the second branch:

```bash
git checkout main
git checkout -b branch-two
```

Modify the same README.md line and commit:

```bash
git add README.md
git commit -m "Updated README in branch two"
```

Merge both branches:

```bash
git checkout main
git merge branch-one
git merge branch-two
```

Resolve the conflict manually by combining both descriptions in README.md.

Complete the merge:

```bash
git add README.md
git commit -m "Resolved README merge conflict"
```

### Merge Conflict Resolution

A merge conflict occurred because two branches modified the same line in README.md. Both changes were reviewed and combined into one meaningful description. The conflict markers were removed, and the resolved file was committed.

## 4. Create Java/Maven .gitignore

The following entries were added to `.gitignore`:

```gitignore
target/
*.class
*.log
.idea/
.vscode/
*.iml
.classpath
.project
.settings/
.DS_Store
Thumbs.db
```

Commit the file:

```bash
git add .gitignore
git commit -m "Added Java Maven gitignore"
```

## 5. Connect to GitHub and Push

Connect the local repository to GitHub:

```bash
git remote add origin https://github.com/Santhiya1005/HCL-Hackathon.git
git remote -v
```

Push the changes:

```bash
git push -u origin main
```

## 6. Pull Operation

After making a change to README.md directly on GitHub, retrieve the latest changes:

```bash
git pull origin main
```

## 7. Verify Git Operations

```bash
git status
git branch
git log --oneline --graph --all
git remote -v
```

## Conclusion

Successfully completed the Git assignment by creating a repository, adding project documentation, creating and merging a feature branch, handling a merge conflict, preparing a Java/Maven `.gitignore`, and demonstrating remote repository push and pull operations.

## GitHub Repository

https://github.com/Santhiya1005/HCL-Hackathon
