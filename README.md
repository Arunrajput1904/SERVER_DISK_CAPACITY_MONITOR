
[README (5).md](https://github.com/user-attachments/files/36471051/README.5.md)
# Server Disk Capacity Monitor

## Project overview

This is a Java command-line application for checking daily disk usage across production servers. It reads server snapshots from `disk_usage.csv` and alert settings from `rules.json`. It checks disk utilization, daily disk growth, estimated days until the disk is full, and inode/disk utilization divergence. When a rule is triggered, the application prints an alert with the date, rule ID, host, and message.

## Requirements and how to run

- Java 17 or newer
- Maven

Keep `disk_usage.csv` and `rules.json` in the project root. Open a terminal in that folder and run:

```bash
mvn clean test
mvn compile exec:java -Dexec.args="disk_usage.csv rules.json"
```

Maven downloads the project dependencies, including Gson, from the dependencies listed in `pom.xml`.

## Main classes

- `Main` receives the CSV and JSON file paths and starts the application.
- `CsvReader` reads the CSV and creates `DiskSnapshot` objects.
- `DiskSnapshot` stores one server's usage details for a date.
- `RulesReader` reads `rules.json` with Gson and creates `Rule` objects.
- `Rule` stores the settings for an alert condition.
- `AlertEngine` checks the four rule types and collects triggered alerts.
- `Alert` stores the date, rule ID, host, and alert message.

The snapshots are sorted by host and date, then grouped by host before the rules are evaluated.

## Tests

`InputReaderTest` currently contains three tests: reading a valid CSV row into a `DiskSnapshot`, rejecting a CSV row with a missing value, and checking that JSON properties are loaded into a `Rule` object. These tests cover the input readers. They do not, by themselves, prove that all four alert calculations are fully tested.

## How I used an AI assistant

I used an AI assistant while learning the requirements and building the application. These are examples of the prompts I gave during the work:

- “Firstly, explain what the project wants and how I should start.”
- “How can I take the input from the CLI as a file, read it with `BufferedReader`, and create `DiskSnapshot` objects?”
- “Can you explain how a CSV line is split and what `-1` means in `split(",", -1)`?”
- “How do I pass the CSV and JSON file paths through the CLI?”
- “Can you explain how to sort the records by host and date, and then group them by host?”
- “How does Gson read `rules.json` and create `Rule` objects?”
- “Can you explain the variables in the `Rule` class with examples?”
- “Please explain how `AlertEngine` calls each method, one method at a time.”
- “Please explain `utilization`, `dailyGrowth`, `daysToFull`, and `inodeDivergence` with examples.”
- “Can you make the implementation and tests smaller and explain how they work?”

## What needed correction

The first Gson-based code did not compile because the Gson library was not included on the classpath. I fixed the dependency setup and added Gson to `pom.xml` so Maven can manage it. I also changed `DiskSnapshot` from a Java record to a normal class with a constructor and getters, to match the project structure I wanted. I checked the suggested logic against the assessment rules and used small examples to understand the threshold boundaries and alert behaviour.

## Verification status

I use sample CSV and JSON files to run the application. The current `InputReaderTest` tests cover CSV reading, missing CSV values, and JSON-to-`Rule` mapping. The four alert methods should also be checked with automated tests and boundary cases before treating the whole application as fully verified.
