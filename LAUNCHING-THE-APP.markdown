## Running TIRA Coders with Maven

The application uses Apache Maven to compile the source code, manage dependencies, and package the application.

### 1. Prerequisites

Install the following software:

- **Java JDK 18 or newer**
- **Apache Maven 3.8 or newer**

Verify the installations by opening Command Prompt or a terminal and running:

```bash
java -version
mvn -version
```

### 2. Download the project

Clone the GitHub repository:

```bash
git clone https://github.com/JasonIAtG/java-algorithms-portfolio.git
```

Alternatively, download the repository as a ZIP file and extract it.

### 3. Open the project directory

Open Command Prompt or a terminal in the project root directory, where the `pom.xml` file is located.

### 4. Build the application

Run the following command:

```bash
mvn clean package -DskipTests
```

Maven will:
- Clean previous build files.
- Compile the Java source files.
- Download the required dependencies automatically.
- Skip test execution.
- Package the application into an executable JAR file.

### 5. Launch the application

After a successful build, run:

```bash
java -jar target/coders-1.0-SNAPSHOT-jar-with-dependencies.jar
```

The TIRA Coders desktop application should now open.

### 6. Troubleshooting

**Maven command is not recognised**

Make sure Apache Maven is installed and its `bin` directory is included in your system PATH.

**Java version error**

Make sure JDK 18 or newer is installed and Maven uses the correct Java installation.

**Build fails**

Check the error messages displayed by Maven. Make sure you are running the commands from the directory containing `pom.xml`.

### Quick launch

Once Java and Maven are installed, you can build and launch the application using these two commands:

```bash
mvn clean package -DskipTests
java -jar target/coders-1.0-SNAPSHOT-jar-with-dependencies.jar
```

**Note:** The `-DskipTests` option skips running tests but still compiles the test source code.

To run mvn with tests use: 
```bash
mvn clean package 
java -jar target/coders-1.0-SNAPSHOT-jar-with-dependencies.jar
```