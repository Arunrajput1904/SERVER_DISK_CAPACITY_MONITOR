# Server Disk Capacity Monitor

## 1. Project Overview

A Java command-line application that reads daily server disk usage from a CSV file and alert configurations from a JSON file.

It evaluates four conditions:

- Disk utilization with hysteresis
- Consecutive daily disk growth
- Estimated days until disk capacity is full
- Inode and disk utilization divergence

## 2. Requirements

- Java 17 or newer
- Maven

Maven automatically downloads the required dependencies.

## 3. How to Run

Run the application tests:

```bash
mvn clean test
```

Run the application:

```bash
mvn compile exec:java -Dexec.args="disk_usage.csv rules.json"
```

## 4. Project Architecture

- **Main:** Coordinates application execution.
- **CsvReader:** Reads CSV and creates DiskSnapshot objects.
- **DiskSnapshot:** Stores daily server usage information.
- **RulesReader:** Reads JSON configurations using Gson.
- **Rule:** Stores alert configuration parameters.
- **AlertEngine:** Evaluates all four alert conditions.
- **Alert:** Stores generated alert information.

## 5. Testing

The InputReaderTest class covers three cases:

1. Valid CSV input: Verifies that CSV rows are converted into DiskSnapshot objects.
2. Invalid CSV input: Verifies that missing values are rejected.
3. JSON input: Verifies that JSON properties are correctly mapped to Rule objects.

## 6. Verification

The application is checked using sample CSV and JSON inputs. Input-reader tests verify valid CSV parsing, missing CSV values, and JSON property mapping.

Additional alert-engine testing is required to verify all four alert conditions and boundary cases.

## 7. AI Assistance

AI assistance was used to understand Java CSV parsing, JSON deserialization, class design, and alert evaluation. The implementation and test cases were reviewed and adapted to the project requirements.
