# Bayt Al Hekma Library Management System

A Java console-based Object-Oriented Programming (OOP) application built to manage the catalogue and member records of **Bayt Al Hekma** community library in memory using fixed-size arrays.

## Features
- **Item Management:** Add and display Books, Magazines, and DVDs with unique positive Catalogue IDs.
- **Member Management:** Register and display Students (max 3 items) and Teachers (max 5 items) with unique positive Membership IDs.
- **Borrowing & Returning:** Enforces borrowing limits, tracks current borrower IDs, and ensures failed operations leave records unchanged.
- **Late Fee Calculation:** Automatically calculates late fees upon return (`EGP 0.50/day` for Books, `EGP 0.25/day` for Magazines, `EGP 1.00/day` for DVDs).
- **Input Validation:** Handles non-numeric inputs, negative values, blank text, duplicate IDs, and full arrays safely without crashing.

## Project Structure
- `LibraryItem.java`: Abstract parent class defining common item attributes, borrowing state, and late fee calculation.
- `Book.java`, `Magazine.java`, `DVD.java`: Concrete item subclasses overriding `getExtraDetail()` with specific late fee rates.
- `Member.java`: Parent class managing member details, borrowing limits, and held item counts.
- `Student.java`, `Teacher.java`: Concrete member subclasses specifying grade/department details and borrowing limits.
- `Library.java`: Core controller managing the 10-slot arrays for items and members, search, and transaction rules.
- `Main.java`: Console menu entry point handling user interaction and input validation.

## How to Compile and Run
1. Open the project in your IDE (e.g., NetBeans) or navigate to the source folder in the terminal.
2. Compile all Java files:
   ```bash
   javac *.java
   ```
3. Run the application from `Main`:
   ```bash
   java Main
   ```
