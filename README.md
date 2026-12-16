# Quiz Application

## Project Description
The Quiz Application is a simple Java-based application that allows users to answer multiple-choice-style quiz questions (text-based answers) and calculate their scores automatically.

The application demonstrates Java programming concepts, Maven project management, JUnit testing, GitHub version control, and GitHub Actions CI.

## Features
- Displays quiz questions.
- Accepts answers from users.
- Checks whether answers are correct.
- Calculates the final score.
- Displays the total score.
- Includes automated JUnit test cases.

## Technologies Used
- Java
- Apache Maven
- JUnit 5
- Git and GitHub
- GitHub Actions

## Project Structure

```text
QuizApplication/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/quizapp/
│   │           ├── Main.java
│   │           └── Quiz.java
│   │
│   └── test/
│       └── java/
│           └── com/quizapp/
│               └── QuizTest.java
│
├── .github/
│   └── workflows/
│       └── maven.yml
│
└── pom.xml
```

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/Harshithaks-bit/QuizApplication.git
```

2. Open the project folder:

```bash
cd QuizApplication
```

3. Build and run the tests:

```bash
mvn clean test
```

4. Run the application using the Main class from your IDE.

## JUnit Test Cases

The project contains 5 test cases:

1. Test question count.
2. Test correct answer.
3. Test wrong answer.
4. Test score calculation.
5. Test partial score.

**Test Result:** 5 tests passed, 0 failures, 0 errors.

## Continuous Integration (CI)

GitHub Actions is configured to automatically build the Maven project and execute JUnit tests whenever code is pushed to the main branch or a pull request is created.

The workflow uses Java 17 and Maven.

## Repository

GitHub: https://github.com/Harshithaks-bit/QuizApplication

## Conclusion

This project demonstrates the development and testing of a Java Quiz Application using Maven and JUnit. GitHub is used for version control, and GitHub Actions automates the build and testing process.
