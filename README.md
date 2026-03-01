# 🎓 Student Management System

A Java console application for managing student information, calculating GPA, and tracking course prerequisites.

---

## 📁 Project Structure

```
├── Main.java       # Entry point — interactive menu
├── info.java       # Stores and saves student information
├── GPA.java        # Calculates weighted GPA
└── courses.java    # Manages course prerequisites
```

---

## ✨ Features

- **Student Info** — Set and save a student's first name, last name, ID, and GPA to a `.txt` file
- **GPA Calculator** — Calculates a weighted GPA based on 3-credit and 2-credit subjects
- **Course Prerequisites** — View, add, and check prerequisites for courses

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher

### Compile
```bash
javac Main.java info.java GPA.java courses.java
```

### Run
```bash
java Main
```

---

## 🗂️ Menu Options

| Option | Description |
|--------|-------------|
| `1` | Set student info (name, ID, GPA) |
| `2` | Save student info to a `.txt` file |
| `3` | Calculate GPA from subject grades |
| `4` | Show prerequisites for a course |
| `5` | Add a prerequisite to a course |
| `6` | Check if a course exists |
| `0` | Exit |

---

## 📐 GPA Calculation

The GPA is calculated using a **weighted mean** formula:

```
GPA = (sum of each grade × its credit hours) / total credit hours
```

**Example input flow:**
```
Enter number of 3-credit subjects: 2
Enter number of 2-credit subjects: 1
Enter grade for 3-credit subject 1: 3.7
Enter grade for 3-credit subject 2: 3.3
Enter grade for 2-credit subject 1: 4.0
Your GPA is: 3.63
```

---

## 📚 Preloaded Course Prerequisites

| Course | Prerequisites |
|--------|--------------|
| Math3 | Math1, Math2 |
| Logic | Electronics |
| OOP | Structure Programming, Intro to CS |
| Web | OOP |
| Structure Programming | Intro to CS |

You can add more at runtime using menu option `5`.

---

## 💾 Student Info File

Choosing option `2` saves the student's data to a file named `<FirstName>.txt` in the working directory:

```
John
Doe
12345
3.75
```

---

## 🔧 Classes Overview

### `info.java`
Holds student data and writes it to a text file via `store_info()`.

### `GPA.java`
Accepts a shared `Scanner` and computes the weighted GPA across 3-credit and 2-credit subjects.

### `courses.java`
Uses a `HashMap<String, ArrayList<String>>` to store and query course prerequisites.

### `Main.java`
Runs the main menu loop, coordinating all three classes with a single shared `Scanner` instance.
