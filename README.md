# 🚀 Docker-Based Testing Environment

A DevOps project that demonstrates website deployment using **Docker** and **Nginx**, followed by automated testing using **Selenium WebDriver**, **Java**, **Maven**, and **TestNG**.

---

## 📌 Project Objective

The objective of this project is to create a Docker-based testing environment where a website is deployed inside a Docker container and automatically tested using Selenium.

This project demonstrates the integration of Docker, Selenium, Maven, TestNG, and GitHub as part of a simple DevOps workflow.

---

# 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Nginx | Web Server |
| Selenium WebDriver | Browser Automation |
| Java | Automation Programming |
| Maven | Build & Dependency Management |
| TestNG | Test Execution Framework |
| Git | Version Control |
| GitHub | Project Repository |
| VS Code | Development Environment |

---

# 📁 Project Structure

```text
DockerTestingEnvironment
│
├── website
│   ├── Dockerfile
│   ├── index.html
│   ├── css
│   ├── js
│   └── images
│
└── automation
    └── AutomationTesting
        ├── src
        ├── pom.xml
        ├── testng.xml
        └── target
```

---

# ⚙️ Project Workflow

```text
Website Source Code
        │
        ▼
Dockerfile
        │
        ▼
Docker Image
        │
        ▼
Docker Container
        │
        ▼
Nginx Web Server
        │
        ▼
Website Running
        │
        ▼
Selenium Automation
        │
        ▼
TestNG Execution
        │
        ▼
Maven Build
        │
        ▼
BUILD SUCCESS
```

---

# ✨ Features

- Website deployment using Docker
- Nginx web server configuration
- Selenium automated testing
- Maven dependency management
- TestNG test execution
- GitHub version control
- Docker container management

---

# 🐳 Docker Commands

## Build Docker Image

```bash
docker build -t dockermart-website .
```

## View Docker Images

```bash
docker images
```

## Start Website Container

```bash
docker start dockermart
```

## Start Selenium Container

```bash
docker start selenium
```

## View Running Containers

```bash
docker ps
```

---

# 🌐 Running the Website

Open the browser and access:

```text
http://localhost:8081
```

The website is served through the Docker container using Nginx.

---

# 🤖 Running Selenium Automation

Navigate to the automation project.

```bash
cd automation/AutomationTesting
```

Execute the tests.

```bash
mvn clean test
```

Expected Result:

```text
BUILD SUCCESS
```

---

# 📊 Project Output

- Docker image created successfully.
- Website deployed using Docker and Nginx.
- Website accessible at:

```
http://localhost:8081
```

- Selenium automatically validates the website.
- Maven displays **BUILD SUCCESS** after successful execution.
- Source code managed using GitHub.

---

# 📸 Project Screenshots

> *(You can add screenshots later.)*

### 📁 Project Folder Structure

_Add Screenshot_

---

### 🐳 Docker Image (`docker images`)

_Add Screenshot_

---

### 📦 Running Containers (`docker ps`)

_Add Screenshot_

---

### 🌐 Website Running

_Add Screenshot_

---

### 🤖 Selenium Test Execution

_Add Screenshot_

---

### ✅ BUILD SUCCESS

_Add Screenshot_

---

### 💻 GitHub Repository

_Add Screenshot_

---

# 🚀 Future Scope

- Jenkins CI/CD Integration
- Docker Compose
- Kubernetes Deployment
- Cloud Deployment (AWS / Azure / GCP)
- Database Integration
- Advanced Selenium Test Cases
- Automated Deployment Pipeline

---

# 👨‍💻 Team Members

| Name | Role |
|------|------|
| Kummari Laxmanna | Docker Deployment, Selenium Automation, Maven, GitHub |
|  Mutholla Likhith Sai| Project Architecture, Docker Operations, Documentation |

---

# 📚 Learning Outcomes

Through this project we learned:

- Docker Containerization
- Website Deployment
- Nginx Configuration
- Selenium Automation
- Maven Build Management
- TestNG Framework
- Git & GitHub Collaboration
- Basic DevOps Workflow

---

# 🎯 Conclusion

This project successfully demonstrates how Docker can be used to deploy a web application and how Selenium can automate testing of the deployed application.

The integration of Docker, Nginx, Selenium, Maven, TestNG, and GitHub provides a simple and effective DevOps workflow that ensures consistent deployment, automated validation, and efficient collaboration.

---

## ⭐ Thank You