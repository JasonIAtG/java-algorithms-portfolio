# TIRA Coders – User Manual

## 1. Introduction

TIRA Coders is a Java desktop application for managing and exploring a phonebook of programmers (coders). It provides functionality for importing and validating phonebook data, switching between different data structures, creating call queues, analysing source code, and visualising relationships between coders.

The application demonstrates the use of data structures and algorithms, including arrays, binary search trees, hash tables, queues, and graphs.

## 2. Starting the Application

Follow instructions in https://github.com/JasonIAtG/java-algorithms-portfolio/blob/main/LAUNCHING-THE-APP.markdown

## 3. Main Application Window

When the application starts, the main window displays the TIRA Coders interface. A separate log window is also opened.

The main window contains:
- **Header:** Application heading and visual elements.
- **Data controls:** Controls for working with the phonebook.
- **Main content area:** Phonebook content.
- **Coder details:** Details of the selected coder.

The application starts with an empty phonebook using the Simple Array implementation.

## 4. Phonebook Menu

The main menu is called **TIRA Coders**. It contains the application's main operations.

## 4. Phonebook Menu

The main menu is called **TIRA Coders**. It contains the application's main operations.

### 4.1 Import JSON Phonebook

1. Select **TIRA Coders → Import JSON phonebook**.
2. Browse to the project directory (repository root).
3. Select the example JSON phonebook file located in the root directory.
4. Confirm the selection.

The application loads the selected phonebook into the currently selected phonebook implementation.

If the file cannot be opened or loaded, an error message is displayed.

**Note:** An example phonebook JSON files are included in the root directory of the project, so you can use it to try out the application.

### 4.2 Clear Phonebook

Select **TIRA Coders → Clear Phonebook** to remove the current phonebook contents.

Use this operation when you want to start with an empty phonebook.

### 4.3 Select Phonebook Implementation

The application supports two phonebook implementations:

- **Simple Array phonebook:** Uses an array-based implementation.
- **BST phonebook:** Uses a Binary Search Tree (BST).

Select the desired implementation from the menu. The application switches the underlying data structure while transferring its observers to the new model.

The BST-specific operations become available when the BST phonebook is selected.

### 4.3 Select Phonebook Implementation

The application supports two phonebook implementations:

- **Simple Array phonebook:** Uses an array-based implementation.
- **BST phonebook:** Uses a Binary Search Tree (BST).

Select the desired implementation from the menu. The application switches the underlying data structure while transferring its observers to the new model.

The BST-specific operations become available when the BST phonebook is selected.

### 4.4 Check JSON File

1. Select **TIRA Coders → Check JSON file**.
2. Choose a JSON file.
3. Wait for the validation result.

If the file passes validation, the application displays a confirmation message. If there is a problem with the file, an error message is displayed.

This operation checks a file without importing it into the phonebook.

### 4.5 Create Call Queue

1. Select **TIRA Coders → Create Call Queue**.
2. Choose a programming language from the selection dialog.
3. The application creates and displays a call queue containing coders associated with the selected language.

This feature demonstrates queue-based data processing.

### 4.6 Count Code Words (hashtable)

1. Select **TIRA Coders → Count Code Words (hashtable)**.
2. Choose a **directory** containing source code files.
3. The application processes the source code files inside the directory and counts the words.
4. A window displays the most frequently occurring code words.

The application displays up to 100 top words and reports the processing time in the console.

This feature demonstrates the use of a hash table for counting and analysing words.

### 4.7 Graph Coders

Select **TIRA Coders → Graph Coders** to create a graph based on the current phonebook data.

If a graph can be created and the phonebook contains coders, a graph window is opened.

This feature demonstrates graph-based data representation and processing.

### 4.8 View Log

Select **TIRA Coders → View Log** to show or hide the separate log window.

The log window can be used to view application-related information.

### 4.9 Analyze the BST

This operation is available when the BST phonebook implementation is selected.

Select **TIRA Coders → Analyze the BST** to run the available BST analysis visitor.

The application displays the analysis result and records the execution time in the measurements.

### 4.10 Export BST to GraphViz .dot File

This operation is also available only when the BST phonebook implementation is selected.

1. Select **TIRA Coders → Export BST to GraphViz .dot file**.
2. The application generates a DOT file named `tree.dot.txt` in the application directory.
3. Use GraphViz to convert the generated DOT file into a graph image.

This feature can be used to inspect the structure of the binary search tree visually.

### 4.11 Exit

Select **TIRA Coders → Exit** to close the application and its open windows.

## 5. Working with the Phonebook

A typical workflow is:

1. Start the application.
2. Import a JSON phonebook.
3. Browse and work with the phonebook using the main interface.
4. Select either the Simple Array or BST implementation.
5. Use the additional menu operations to analyse or visualise the data.

You can clear the phonebook at any time to remove its current contents.

## 6. Error Messages and Troubleshooting

### Application does not start

- Check that a JDK is installed.
- Make sure the application was compiled successfully.

### JSON file cannot be imported

- Make sure the selected file is a valid phonebook JSON file.
- Try using **Check JSON file** before importing it.
- Check that the file is accessible and not damaged.

### Graph or BST operations are unavailable

- Select **BST phonebook** to enable the BST-specific operations.
- Make sure the phonebook contains data before trying to create a graph.

### Code word counting does not produce results

- Select a **directory** containing source code files.
- Make sure the directory can be accessed by the application.

## 7. Dependencies

The application uses the JSON-java library (`org.json`) for reading and processing JSON data.

The required library file is:

`json-20240303.jar`

The JAR file must be available on both the compilation and runtime classpaths.

## 8. Notes

Some operations depend on the selected phonebook implementation and the availability of the corresponding data. The application may also display a message when a feature has not been implemented.

