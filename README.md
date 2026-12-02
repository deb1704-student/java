# ☕ Java Mastery

![Java](https://img.shields.io/badge/Java-21%20LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-JavaFX%2021.0.8-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![DSA](https://img.shields.io/badge/Focus-Core%20Java%20%7C%20OOP%20%7C%20DSA%20%7C%20GUI-2EA44F?style=for-the-badge)

A structured, hands-on **Java learning and problem-solving repository** — progressing from core Java syntax and Object-Oriented Programming to Data Structures & Algorithms, Desktop GUI development (AWT, Swing, JavaFX), and multi-class console applications.

---

## 📌 Table of Contents

- [Repository Structure](#-repository-structure)
- [What's Inside](#-whats-inside)
  - [1. Core & Modern Java (`Java/`)](#1-core--modern-java-java)
  - [2. Data Structures & Algorithms (`DSA/`)](#2-data-structures--algorithms-dsa)
  - [3. Mini Projects (`Projects/`)](#3-mini-projects-projects)
  - [4. Desktop GUI & JavaFX (`GUI/` & `JavaFX-Test/`)](#4-desktop-gui--javafx-gui--javafx-test)
  - [5. Practice Exercises (`Practice/`)](#5-practice-exercises-practice)
- [Getting Started & How to Run](#-getting-started--how-to-run)
- [Learning Roadmap](#-learning-roadmap)

---

## 🗂 Repository Structure

```text
Java-Mastery/
├── Java/                          # Core language fundamentals, OOP & Java 8+ features
│   ├── Functions & Methods/       # Modular functions, binary/decimal conversion, recursion
│   ├── Generics/                  # Generic classes, stacks & type-safe containers
│   ├── Lambda Expressions/        # Functional interfaces & lambda examples
│   ├── MultiThreading/            # Thread & Runnable concurrency examples
│   ├── Oops/                      # Encapsulation, inheritance, polymorphism, abstraction
│   └── *.java / notes.txt         # Basics, datatypes, operators, loops, bitwise ops
│
├── DSA/                           # Data Structures & Algorithms
│   ├── Arrays/                    # Arrays, ArrayLists, 2D matrices, Strings, Two-Pointer problems
│   ├── BackTracking/              # Recursion & backtracking exercises
│   ├── Divide & Conquer/          # Merge Sort, Quick Sort, Rotated Sorted Array search
│   ├── Greedy/                    # Classic greedy optimization problems
│   ├── Hashing/                   # HashMap, LinkedHashMap, TreeMap & problem-solving
│   ├── Linked List/               # Custom Linked List implementation
│   ├── Sorting/                   # Study notes
│   ├── Stack & Queue/             # Stack, Queue, and Deque implementations
│   ├── Dynamic Programming/       # Upcoming module
│   ├── Graphs/                    # Upcoming module
│   └── Trees/                     # Upcoming module
│
├── Projects/                      # Multi-class console applications
│   ├── BankSystem/                # OOP-based banking CLI with custom exceptions
│   └── NumberGuessingGame/        # Interactive guessing game with scoreboard tracking
│
├── GUI/                           # Java AWT & Swing desktop GUI experiments
│   ├── buttondemo/                # AWT Button + ActionListener counter app
│   ├── firstapp/                  # AWT Frame, Label, TextField & Button layout
│   └── *.java / notes.txt         # Swing examples & event-handling notes
│
├── JavaFX-Test/                   # Maven-based JavaFX 21.0.8 starter project
│   ├── pom.xml
│   └── src/main/java/com/salon/Main.java
│
├── Practice/                      # Standalone OOP & problem-solving drills
│   ├── Admission.java
│   ├── BookDemo.java
│   ├── ListDemo.java
│   ├── Sheets.java
│   └── SimpleStack.java
│
├── .gitignore                     # Ignores compiled *.class files, target/, IDE & OS files
└── README.md
```

---

## 📚 What's Inside

### 1. Core & Modern Java (`Java/`)

Covers foundational syntax through object-oriented design and modern Java features:

| Topic | Folder / Files | Key Concepts Covered |
| :--- | :--- | :--- |
| **Language Basics** | [`Java/`](./Java) | `JavaBasics.java`, `Datatypes.java`, `Size.java`, `Operators.java`, `Conditions.java`, `Loops.java`, `BitWise.java` |
| **Functions & Recursion** | [`Java/Functions & Methods/`](./Java/Functions%20%26%20Methods) | Method parameters & return values (`Fun1.java`, `Fun2.java`), Binary-to-Decimal (`BinDec.java`), Recursion (`Rec1.java`) |
| **Object-Oriented Programming** | [`Java/Oops/`](./Java/Oops) | Classes & objects, constructors, inheritance, polymorphism, abstraction, interfaces (`OOPS1.java`–`OOPS4.java`) |
| **Generics** | [`Java/Generics/`](./Java/Generics) | Generic type parameters, custom generic stack & exceptions (`GenericDemo.java`, `SImpleStack.java`) |
| **Lambda Expressions** | [`Java/Lambda Expressions/`](./Java/Lambda%20Expressions) | `@FunctionalInterface`, lambda syntax, variable capture (`MyLambda1.java`) |
| **Multithreading** | [`Java/MultiThreading/`](./Java/MultiThreading) | `Runnable` & `Thread` concurrency, thread lifecycle & parallel array/factorial tasks (`Test.java`, `TestRunnable.java`) |

---

### 2. Data Structures & Algorithms (`DSA/`)

Problem-solving implementations organized by algorithmic pattern:

| Module | Directory | Highlights |
| :--- | :--- | :--- |
| **Arrays, ArrayLists & Strings** | [`DSA/Arrays/`](./DSA/Arrays) | Subarray max sum (`Arr_3.java`), Trapping Rainwater (`Arr_4.java`), Best Time to Buy & Sell Stock (`Arr_5.java`), Container With Most Water (`AL2.java`), Pair Sum (`PairSum1.java`, `PairSum2.java`), `ArrayList` iterator/binary search (`ListDemo.java`), Spiral Matrix (`SpiralMatrices.java`), Strings (`Strings1.java`) |
| **Backtracking** | [`DSA/BackTracking/`](./DSA/BackTracking) | Array backtracking foundations (`BT1.java`) |
| **Divide & Conquer** | [`DSA/Divide & Conquer/`](./DSA/Divide%20%26%20Conquer) | `MergeSort.java`, `QuickSort.java`, Search in Rotated Sorted Array (`SortRotate.java`) |
| **Greedy Algorithms** | [`DSA/Greedy/`](./DSA/Greedy) | `ActivitySelection.java`, `FractionalKnapSack.java`, `IndianCoins.java`, `JobSequencing.java`, `MaxLenChainOfPairs.java`, `MinimumSumABsDiff.java` |
| **Hashing** | [`DSA/Hashing/`](./DSA/Hashing) | `HashMap`, `LinkedHashMap`, `TreeMap` (`H1.java`, `H2.java`, `LH1.java`, `TM1.java`), `MajorityElement.java`, `ValidAnagram.java` |
| **Linked List** | [`DSA/Linked List/`](./DSA/Linked%20List) | Singly Linked List operations (`LL1.java`) |
| **Stack & Queue** | [`DSA/Stack & Queue/`](./DSA/Stack%20%26%20Queue) | `StackB.java`, `QueueB.java`, `DequeB.java` |
| **Trees, Graphs & DP** | [`Trees`](./DSA/Trees) · [`Graphs`](./DSA/Graphs) · [`DP`](./DSA/Dynamic%20Programming) | Placeholder folders prepared for upcoming modules |

---

### 3. Mini Projects (`Projects/`)

#### 🏦 [Console Bank System](./Projects/BankSystem)
A menu-driven banking application built using OOP principles (inheritance, polymorphism, composition, and custom exception handling):
- **Classes:** `Main`, `Bank`, `Account`, `SavingsAccount`, `CurrentAccount`, `Transaction`, `InsufficientFundsException`
- **Features:** Open Savings or Current accounts (`ACC1001`, ...), deposit, withdraw with balance/overdraft validation, account-to-account transfers, mini transaction statements, and annual interest calculation for Savings accounts.

#### 🎯 [Number Guessing Game](./Projects/NumberGuessingGame)
A clean, multi-class CLI game with input validation and session statistics:
- **Classes:** `Main`, `Game`, `ScoreBoard`
- **Features:** Guess a random number between `1` and `100` within `7` attempts, safe parsing for invalid inputs, replay loop, and win/loss/average-attempts summary.

---

### 4. Desktop GUI & JavaFX (`GUI/` & `JavaFX-Test/`)

- **[`GUI/`](./GUI):** Hands-on AWT (`Frame`, `FlowLayout`, `ActionListener`) and Swing (`JFrame`, `JButton`, `JTextField`) mini apps (`SimpleGui.java`, `ButtonDemo.java`, `AdmissionCount.java`, `buttondemo/ButtonDemo.java`, `firstapp/FirstApp.java`).
- **[`JavaFX-Test/`](./JavaFX-Test):** Maven-configured **Java 21 + JavaFX 21.0.8** starter window (`com.salon.Main`) using `javafx-controls`, `javafx-fxml`, and `javafx-maven-plugin`.

---

### 5. Practice Exercises (`Practice/`)

- [`Sheets.java`](./Practice/Sheets.java) — Demonstrates runtime polymorphism and `Comparator` sorting across `Circle`, `Rectangle`, and `Triangle` objects by computed area.
- [`BookDemo.java`](./Practice/BookDemo.java) — Package and class exercise (`bookpack`).
- [`Admission.java`](./Practice/Admission.java), [`ListDemo.java`](./Practice/ListDemo.java), [`SimpleStack.java`](./Practice/SimpleStack.java) — Additional OOP, collections, and generic stack practice drills.

---

## 🚀 Getting Started & How to Run

### Prerequisites

- **Java Development Kit (JDK) 21+** (recommended — matches `JavaFX-Test/pom.xml` and modern `switch` expressions in `Projects/BankSystem`)
- **Apache Maven 3.8+** (only required for `JavaFX-Test/`)
- Verify your setup:
  ```bash
  java -version
  javac -version
  ```

### Clone the Repository

```bash
git clone https://github.com/deb1704-student/java.git
cd java
```

### Running Programs

Depending on the folder, files are either standalone, inside a Java `package`, or part of a multi-file project:

#### 1. Standalone Single-File Programs (No `package` declaration)
Most files in `Java/` and `DSA/` can be run directly using Java's single-file launcher (Java 11+):
```bash
java "DSA/Arrays/Arr_4.java"
```
Or compile and run explicitly:
```bash
cd "DSA/Greedy"
javac ActivitySelection.java
java ActivitySelection
```

#### 2. Packaged GUI Programs (`GUI/`)
Files inside `GUI/` declare packages (`package GUI;`, `package GUI.buttondemo;`, `package GUI.firstapp;`), so run them from the **repository root**:
```bash
javac GUI/ButtonDemo.java
java GUI.ButtonDemo
```
```bash
javac GUI/buttondemo/ButtonDemo.java
java GUI.buttondemo.ButtonDemo
```

> **Note:** `Java/Oops/OOPS1.java`–`OOPS4.java` declare `package Oops;` and `DSA/BackTracking/BT1.java` declares `package BackTracking;`. Compile them into an output folder or matching package root:
> ```bash
> javac -d out "Java/Oops/OOPS1.java"
> java -cp out Oops.OOPS1
> ```

#### 3. Multi-File Console Projects (`Projects/`)
Compile all `.java` files inside the project directory and run `Main`:

**Bank System:**
```bash
cd Projects/BankSystem
javac *.java
java Main
```

**Number Guessing Game:**
```bash
cd Projects/NumberGuessingGame
javac *.java
java Main
```

#### 4. JavaFX Starter App (`JavaFX-Test/`)
Requires Maven and an internet connection on first run to fetch JavaFX dependencies:
```bash
cd JavaFX-Test
mvn javafx:run
```

---

## 🗺 Learning Roadmap

- [x] Java Basics, Operators, Loops, Bitwise Operations & Functions
- [x] Object-Oriented Programming (Encapsulation, Inheritance, Polymorphism, Abstraction)
- [x] Generics, Lambda Expressions & Multithreading
- [x] Arrays, ArrayLists, Strings & 2D Matrices
- [x] Divide & Conquer, Backtracking, Greedy & Hashing
- [x] Linked Lists, Stacks & Queues
- [x] Console Projects (`BankSystem`, `NumberGuessingGame`)
- [x] Desktop GUI Basics (AWT, Swing, JavaFX setup)
- [ ] Trees & Binary Search Trees
- [ ] Graphs & Shortest Path Algorithms
- [ ] Dynamic Programming

---

<p align="center">
  <b>Learn → Build → Solve → Refactor → Repeat</b>
</p>
