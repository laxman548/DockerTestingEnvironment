# Docker-Based Testing Environment

## Project Overview

This project demonstrates the deployment of a website using Docker and Nginx, followed by automated testing using Selenium WebDriver, Java, Maven, and TestNG. The project provides a simple DevOps workflow by combining containerization, automated testing, and version control.

---

## Objective

The main objective of this project is to:

- Deploy a website inside a Docker container.
- Host the website using Nginx.
- Perform automated testing using Selenium.
- Manage dependencies using Maven.
- Execute test cases using TestNG.
- Maintain source code using GitHub.

---

## Technologies Used

- Docker
- Nginx
- Selenium WebDriver
- Java
- Maven
- TestNG
- Git
- GitHub
- Visual Studio Code

---

## Project Structure

```text
DockerTestingEnvironment
│
├── website
│   ├── Dockerfile
│   ├── index.html
│   ├── css
│   ├── js
│
└── automation
    └── AutomationTesting
        ├── src
        ├── pom.xml
        └── testng.xml
```

---

## Project Workflow

```
Website Source Code
        ↓
Dockerfile
        ↓
Docker Image
        ↓
Docker Container
        ↓
Nginx Web Server
        ↓
Website Running
        ↓
Selenium Automation
        ↓
TestNG
        ↓
Maven
        ↓
BUILD SUCCESS
```

---

## Features

- Website deployment using Docker.
- Website hosting using Nginx.
- Automated testing using Selenium.
- Dependency management using Maven.
- Test execution using TestNG.
- Version control using GitHub.

---

## Docker Commands

Build Docker Image

```bash
docker build -t dockermart-website .
```

View Docker Images

```bash
docker images
```

Start Website Container

```bash
docker start dockermart
```

Start Selenium Container

```bash
docker start selenium
```

View Running Containers

```bash
docker ps
```

---

## Running the Website

Open the browser and access:

```
http://localhost:8081
```

---

## Running the Automation Tests

Navigate to the automation project:

```bash
cd automation/AutomationTesting
```

Execute the test:

```bash
mvn clean test
```

Expected Output:

```
BUILD SUCCESS
```

---

## Project Output

- Docker image created successfully.
- Website deployed inside a Docker container.
- Website accessible at **http://localhost:8081**.
- Selenium automation executed successfully.
- Maven displays **BUILD SUCCESS**.
- Project stored in GitHub for version control.

---

## Future Scope

- Integrate Jenkins for CI/CD.
- Use Docker Compose for multi-container deployment.
- Deploy the application on cloud platforms such as AWS or Azure.
- Implement Kubernetes for container orchestration.
- Add more Selenium test cases for complete application testing.

---

## Team Members

- Kummari Laxmanna – Docker Deployment, Selenium Automation, Maven, GitHub
- Mutholla Likhith Sai – Project Architecture, Docker Operations, Documentation

---

## Learning Outcomes

Through this project, we learned:

- Docker containerization
- Website deployment using Nginx
- Selenium automation
- Maven build management
- TestNG framework
- Git and GitHub collaboration
- Basic DevOps workflow

---

## Conclusion

This project demonstrates how Docker can be used to deploy a web application and how Selenium can automate the testing of the deployed application. It provides a simple DevOps workflow by integrating Docker, Nginx, Selenium, Maven, TestNG, and GitHub.
