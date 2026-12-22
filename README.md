# Library Management System

## Objective
A console-based Java application to manage books and basic library operations.

## Features Implemented
- Add a new book
- View all books
- Search a book by ID or title
- Issue a book
- Return a book
- Remove a book
- Input validation and duplicate ID check

## Technologies Used
- Java (JDK 25)
- VS Code

## File Structure
library_management_system/
├── src/
│   ├── Book.java
│   ├── Library.java
│   └── Main.java
└── README.md

## How to Compile and Run
javac -d bin src\*.java
java -cp bin Main

## Sample Output
===== Library Management System =====
1. Add Book
2. View Books
...
Enter your choice: 4
Enter book ID to issue: 1
Book Issued Successfully.
Book ID: 1
Title: alchemist
Status: Issued

## Author
Hiteshi Pise