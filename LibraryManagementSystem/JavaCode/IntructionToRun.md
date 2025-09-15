# Library Management System - Learning Guide

## System Overview
A simple console-based library management system with 3 core classes:
- **Book**: Represents individual books with title, author, and availability status
- **Library**: Manages collection of books and operations (add, borrow, return)
- **App**: Main class with user interface and menu system

## How to Run
1. Compile: `javac App.java Book.java Library.java`
2. Run: `java App`

## System Features
- View all books with availability status
- Borrow books (marks as unavailable)
- Return books (marks as available)
- Pre-loaded with 3 sample books

## Key Learning Points
- **Object-Oriented Design**: Classes with encapsulation
- **ArrayList Usage**: Dynamic collection management
- **Console I/O**: Scanner for user input
- **Control Flow**: Switch statements and loops
- **String Comparison**: Case-insensitive matching with `equalsIgnoreCase()`

## Code Structure Analysis
- **Book.java**: Simple data class with display method
- **Library.java**: Business logic for book operations
- **App.java**: User interface and main program loop

## Menu Options
1. Show All Books - Displays entire collection
2. Borrow Book - Enter title to check out
3. Return Book - Enter title to return
4. Exit - Terminates program