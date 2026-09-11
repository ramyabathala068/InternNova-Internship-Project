# Student Management System

## Project Description

The **Student Management System** is a console-based Java application used to manage student records efficiently. It allows users to add, delete, search, update, view, and sort student information such as name, ID, age, course, and marks.

The project is developed using core Java concepts and demonstrates the practical use of **Object-Oriented Programming, ArrayList, Comparator, encapsulation, constructors, getters/setters, and exception handling**.

## Features

* **Add Student**

  * Add a new student with name, ID, age, course, and marks.
  * Validates student details.
  * Prevents duplicate student IDs.

* **Delete Student**

  * Delete a student using their ID.
  * Delete students using their name.

* **Search Student**

  * Search for a student using their ID.
  * Search for a student using their name.

* **Update Student**

  * Update student ID.
  * Update student name.
  * Update student age.
  * Update student course.
  * Update student marks.

* **View Student**

  * View students by ID.
  * View students by name.
  * View students by age.
  * View students by course.
  * View students by marks.

* **Sort Students**

  * Sort students by ID.
  * Sort students by name.
  * Sort students by age.
  * Sort students by course.
  * Sort students by marks.

* **Show All Students**

  * Display all student records currently stored in the system.

* **Exception Handling**

  * Handles invalid input using `InputMismatchException`.

## Technologies Used

* **Java**
* **Java Collections Framework**
* **ArrayList**
* **Comparator**
* **Git**
* **GitHub**

## Java Concepts Used

The project demonstrates the following Java concepts:

* Classes and Objects
* Constructors
* Encapsulation
* Access Modifiers
* Private Data Members
* Getters and Setters
* `this` keyword
* Methods
* ArrayList
* Generics
* Comparator
* Sorting Collections
* Loops
* Conditional Statements
* Exception Handling
* `InputMismatchException`
* Scanner for User Input

## Project Structure

```text
StudentManagementSystem/
│
├── StudentManager/
│   └── Student.java
│
├── StudentManagementSystem.java
│
└── README.md
```

### Main Classes

**Student.java**

* Stores student information.
* Contains private fields for student details.
* Provides constructors, getters, setters, and `displayDetails()`.

**StudentManagementSystem.java**

* Contains the student management operations.
* Handles adding, deleting, searching, updating, viewing, and sorting students.
* Contains the main menu and user interaction.

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/ramyabathala068/InternNova-Internship-Project.git
```

### 2. Open the Project

Open the project in any Java-supported IDE such as:

* IntelliJ IDEA
* Eclipse
* Visual Studio Code

### 3. Compile the Program

Navigate to the project directory and compile the Java files.

```bash
javac StudentManager/Student.java StudentManagementSystem.java
```

### 4. Run the Program

```bash
java Main
```

Follow the menu displayed in the console to perform different operations.

## Sample Output

```text
===== Student Management System =====

1. Add Student
2. Delete Student
3. Search Student
4. Update Student
5. Sort Students
6. View Student
7. Show All Students
8. Exit

Enter your choice:
```

### Adding a Student

```text
Enter Student Name: Ramya
Enter Student ID: 200101
Enter Student Age: 21
Enter Student Course: Java
Enter Student Marks: 8.5

Student added successfully!
```

## Future Improvements

The following features can be added to improve the project in the future:

* Store student records permanently using **file handling**.
* Add a **database** such as MySQL for persistent storage.
* Add a graphical user interface using **JavaFX or Swing**.
* Add login and authentication functionality.
* Add more advanced search and filtering options.
* Improve input validation and error handling.
* Add reports such as average marks and top-performing students.
* Add unit testing using **JUnit**.

## Author

**Ramya**

This project was developed as a Java learning project to gain practical experience with **Object-Oriented Programming and Java Collections**.

