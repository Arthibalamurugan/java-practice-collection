# Java Practice Collection

## Project Overview

This repository contains a curated collection of Java practice programs organized into clean, package-based modules. The code is structured for readability, maintainability, and easy navigation by recruiters or learning collaborators.

## Folder Structure

```
src/
 └── com/
     └── arthi/
         └── javapractice/
             ├── basic/
             ├── patterns/
             ├── arrays/
             ├── strings/
             ├── numbers/
             ├── recursion/
             ├── searching/
             ├── sorting/
             ├── mathematics/
             └── miscellaneous/
```

- `patterns/` contains pyramid, diamond, triangle, and star pattern programs.
- `arrays/` contains array-based exercises and algorithms.
- `strings/` contains string manipulation examples.
- `numbers/` contains numeric algorithms and number-based programs.
- `recursion/` contains recursive implementations.
- `mathematics/` contains number theory and math-focused examples.
- `basic/`, `searching/`, `sorting/`, and `miscellaneous/` are reserved for future practice expansions.

## Topics Covered

- Pattern printing (pyramids, triangles, diamonds, stars)
- Array operations (duplicate detection, maximum element)
- String manipulation and swapping techniques
- Number manipulation, palindrome checks, and digit operations
- Recursive algorithms such as factorial and Fibonacci
- Package-based Java project organization

## Technologies Used

- Java 17+ (compatible with standard JDK tooling)
- VS Code or any Java IDE
- Standard Java library (`java.util`)

## How to Run

1. Open the repository in VS Code or another Java IDE.
2. Compile the project from the repository root using:

```bash
javac -d bin src/com/arthi/javapractice/**/*.java
```

3. Run a single program with its fully qualified package name. For example:

```bash
java -cp bin com.arthi.javapractice.numbers.PalindromeNumber
```

4. Alternatively, run individual `.java` files from an IDE after importing the project.

## Future Improvements

- Add sorting algorithm implementations to `sorting/`
- Add searching algorithm implementations to `searching/`
- Add more basic and miscellaneous practice programs
- Add unit tests using JUnit for key examples
- Add a build script (`build.gradle` or `pom.xml`) for easier dependency management
