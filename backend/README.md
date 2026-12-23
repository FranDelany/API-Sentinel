
# API Sentinel

## About the Project
API Sentinel is a Java-based API Monitoring System that helps users monitor and manage API endpoints.

It allows users to add, view, search, and delete APIs. It also checks API availability, measures response time, stores monitoring history, and generates health reports.

## Features
- Add API details
- View all saved APIs
- Search APIs
- Delete APIs
- Check API status
- Measure response time
- Store API monitoring history
- Generate API health reports
- Validate API URLs
- Handle connection failures

## Technologies Used
- Java
- Java Collections (ArrayList)
- HTTPURLConnection
- File Handling
- Git and GitHub

## How to Run

1. Clone the repository.
2. Open the project folder.
3. Navigate to the backend folder.
4. Compile the Java files:

```bash
javac Main.java ApiDetails.java ApiManager.java ApiMonitor.java ApiStorage.java ApiHistory.java
```

5. Run the application:

```bash
java Main
```

## Project Structure

```text
API-Sentinel/
├── backend/
│   ├── Main.java
│   ├── ApiDetails.java
│   ├── ApiManager.java
│   ├── ApiMonitor.java
│   ├── ApiStorage.java
│   └── ApiHistory.java
└── README.md
```

## Author
Fran Delany

## Project Status
Completed initial console-based implementation.
