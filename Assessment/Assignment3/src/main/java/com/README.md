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

Resolve
