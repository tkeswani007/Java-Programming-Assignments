# Java Programming Assignments

A collection of 21 Java programming assignments completed during the **Third Semester** of the **Bachelor of Computer Applications (BCA)** program (2026–2027).

## Author Details

* **Name:** Tarun Keswani
* **Course:** Bachelor of Computer Applications (BCA) — 3rd Semester

## Repository Structure

    ├── README.md
    ├── tarun keswani java programming assignment.pdf
    └── java prog/
        └── java programming assignments/
            ├── assignment1/
            ├── assignment2/
            ├── ...
            └── assignment21/

Each `assignment<N>` directory contains the Java source file (`.java`) along with its corresponding terminal or GUI output screenshots (`ass<N>.png` / `.jpg`).

## How to Compile and Run

1. Navigate to the desired assignment folder:

       cd "java prog/java programming assignments/assignment1"

2. Compile the Java source file:

       javac assignment1.java

3. Run the compiled class (check the class name inside each file, as some use `Assignment<N>` or `ass<N>`):

       java assignment1

   *(Note: Assignments 17 and 18 use `javax.swing.JOptionPane` for dialog input and require a desktop environment.)*

## Assignments Index

| # | Folder | Topic & Description |
| :--- | :--- | :--- |
| **01** | `assignment1` | **Electricity Bill Calculator** — Calculates slab-based electricity charges and meter fees using `Scanner` and `if-else` statements. |
| **02** | `assignment2` | **Leap Year Checker** — Checks whether a given year is a leap year using the ternary conditional operator (`?:`). |
| **03** | `assignment3` | **Digit Arrangement Pattern** — Rearranges digits from `1` to `n` (e.g., `5` -> `13542`) in a single integer variable using a `while` loop without strings. |
| **04** | `assignment4` | **Armstrong Numbers Generator** — Finds and prints all Armstrong numbers up to a user-defined limit using loops and `Math.pow()`. |
| **05** | `assignment5` | **Pyramid & Dash Patterns** — Prints a star pyramid, alternating dash/asterisk lines, and a palindromic number pyramid. |
| **06** | `assignment6` | **String & Wave Patterns** — Prints a shrinking substring pattern (`RAHUL` to `R`) and an `x` zig-zag wave grid. |
| **07** | `assignment7` | **GCD & Even/Odd Digit Analyzer** — Class-based program to find the Greatest Common Divisor of two numbers and the sum/count of even and odd digits. |
| **08** | `assignment8` | **Mathematical Series Summation** — Computes and prints the sum of squares ($1^2 + 2^2 + \dots + n^2$) and cumulative natural number sums ($1 + (1+2) + \dots$). |
| **09** | `assignment9` | **Reverse Word Order in String** — Reverses word order (`Hello World` -> `World Hello`) both with `String.split()` and manually without built-in string functions. |
| **10** | `assignment10` | **Title Case Converter** — Capitalizes the first letter of each word in a multi-word string using character array manipulation. |
| **11** | `assignment11` | **Top Three Maximum Elements** — Reads an integer array from the user and finds the first, second, and third maximum values. |
| **12** | `assignment12` | **Array Sorting Algorithms** — Sorts an array in ascending order using Insertion Sort and Bubble Sort implementations. |
| **13** | `assignment13` | **Array Left Rotation** — Shifts all elements before a user-specified position `k` to the end of the array. |
| **14** | `assignment14` | **Matrix Multiplication** — Validates dimensions and multiplies two user-input matrices up to $3 \times 3$ using class methods. |
| **15** | `assignment15` | **Matrix Operations** — Displays a $3 \times 3$ matrix along with its primary diagonal, reverse diagonal, transpose, and row-wise sums. |
| **16** | `assignment16` | **Contiguous Sub-Number Generator** — Prints all contiguous digit combinations of a number (e.g., `123` -> `1 12 123 2 23 3`) without using strings. |
| **17** | `assignment17` | **Binary to Decimal Converter** — Converts a binary number entered via a `JOptionPane` dialog into decimal inside a class constructor. |
| **18** | `assignment18` | **Prime Digits Product (Inheritance)** — Uses single-level inheritance and constructors with `JOptionPane` input to multiply all prime digits in a 4-digit number. |
| **19** | `assignment19` | **Password Strength Validator** — Validates whether a password includes uppercase, lowercase, digit, special symbol, no spaces, and at least 8 characters. |
| **20** | `assignment20` | **Sum of Integers in a Sentence** — Parses a string character by character and calculates the sum of all multi-digit positive integers within it. |
| **21** | `assignment21` | **Adjacent Digit Swapper** — Swaps even- and odd-indexed digits of a user-entered integer (e.g., `4159` -> `1495`, `215` -> `125`). |
