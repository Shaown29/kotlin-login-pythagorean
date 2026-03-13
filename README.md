# Kotlin Login Verification & Pythagorean Checker

## Overview

This project is a **Kotlin console application** developed for a **Software Quality assignment**.
The program performs **user authentication** and then checks whether three numbers satisfy the **Pythagorean theorem**.

The application also includes **input validation**, ensuring that incorrect inputs restart the program instead of terminating it.

---

## Features

### 1. Login Verification

The program requires the user to enter valid login credentials.

Conditions:

* Username must contain **exactly 6 alphabetic characters**
* Username **cannot contain numbers or symbols**
* Password must **contain the keyword `SWUSTCST`**

If any login condition fails, the program **restarts automatically**.

---

### 2. Pythagorean Number Validation

After successful login, the program asks the user to input **three numbers**.

The program verifies if the numbers satisfy the **Pythagorean theorem**:

a² + b² = c²

Example valid Pythagorean triple:

3, 4, 5

Because:

3² + 4² = 9 + 16 = 25 = 5²

---

### 3. Input Validation

The program prevents invalid mathematical inputs.

Rules:

* Numbers **cannot be zero**
* Numbers **cannot be negative**
* Only **positive integers** are accepted

If invalid numbers are entered, the program **restarts**.

---

### 4. Program Flow Control

The application uses a **loop-based validation system**.

Behavior:

* If login fails → program restarts
* If number input is invalid → program restarts
* If all conditions are satisfied → program displays the result and finishes execution

---

## Technologies Used

* **Kotlin**
* **IntelliJ IDEA**
* **Git**
* **GitHub**

---

## Project Structure

src/
└── Main.kt

Main.kt contains the full implementation including:

* Login validation
* Input handling
* Pythagorean calculation
* Program restart logic
* Header and footer display functions

---

## Example Execution

Enter Username (6 letters only): samrat
Enter Password (must contain SWUSTCST): abcSWUSTCST

Login Successful

PYTHAGOREAN CHECK

Enter number 1: 3
Enter number 2: 4
Enter number 3: 5

Result: These numbers ARE Pythagorean.

Program Finished

---

## Author

**Shawon Abir**

Software Quality Assignment
Kotlin Console Application
