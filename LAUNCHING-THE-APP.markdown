## How to Download and Run the Application

The TIRA Coders application can be downloaded and run locally on Windows.

### Requirements

Before running the application, make sure you have:

- Java JDK installed (including `javac`).
- Git installed (optional, if downloading through Git).
- Windows operating system.

You can verify your Java installation by opening Command Prompt and running:

```cmd
java -version
javac -version
```

### Step 1: Download the Repository

Clone the repository:

```cmd
git clone https://github.com/JasonIAtG/java-algorithms-portfolio.git
```

Alternatively, download the repository as a ZIP file using GitHub's **Code → Download ZIP** option.

### Step 2: Run the Application

1. Open the downloaded project folder.
2. Locate the `run.bat` file.
3. Double-click `run.bat`.
4. The script automatically compiles the Java source files, copies the required resources, and launches the application.

No manual compilation commands are required.

### Main Application

The main application class is:

`oy.interact.tira.TIRACodersApp`

### Source Code

The application source code is located in:

`src/main/java/oy/interact/tira/`

The application also uses resources located in:

`src/main/resources/`

### Troubleshooting

- If Java is not recognized, install a Java JDK and configure your PATH.
- If compilation fails, check that all project files and the JSON library are present.
- If the application does not start, check the error messages displayed in the command window.
