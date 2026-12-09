# Smart Log Anomaly Detector

## About the Project
Smart Log Anomaly Detector is a Java-based application that analyzes server log files and identifies repeated errors and sudden increases in error frequency.

## Features
- Reads log messages from a text file.
- Counts repeated error messages using HashMap.
- Detects error spikes using the Sliding Window technique.
- Displays total log entries and total errors.
- Generates an error analysis report.

## Technologies Used
- Java
- File Handling
- HashMap
- ArrayList
- Sliding Window Algorithm

## Project Structure
```text
SmartLogAnomalyDetector/
│
├── LogAnalyzer.java
├── sample.log
└── README.md
```

## How to Run

1. Clone or download this repository.
2. Open the project folder in the terminal.
3. Compile the Java file:

```bash
javac LogAnalyzer.java
```

4. Run the application:

```bash
java LogAnalyzer
```

## Sample Output
The application displays:
- Total log entries
- Total errors
- Repeated error messages
- Error spike detection details

## Concepts Demonstrated
This project demonstrates Java file handling, HashMap, ArrayList, and the Sliding Window algorithm.
