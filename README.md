# ☕ Java Quiz Application

> *"How well do you really know Java? Time to find out."*

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)
![CLI](https://img.shields.io/badge/Interface-CLI-lightgrey?style=for-the-badge)

---

## 🧠 What Is This?

A **command-line Java Quiz Application** built as a mini project to demonstrate core **Object-Oriented Programming (OOP)** concepts. It fires 5 Java fundamentals questions at you, grades your answers on the spot, and wraps up with a performance summary.

Think of it as a tiny competitive exam — but just you, your terminal, and your Java knowledge.

---

## ✨ Features

| Feature | Description |
|---|---|
| 📋 Multiple Choice | 4 options per question (A / B / C / D) |
| ✅ Instant Feedback | Know right away if you're right or wrong |
| 🏆 Score Summary | Final score + percentage at the end |
| 💬 Performance Badge | Excellent / Good / Better luck next time |
| 🔁 Replayable | Just re-run the program to quiz again |

---

## 📚 Topics Covered in the Quiz

The quiz tests your knowledge on:

- 🔢 Primitive data types in Java (`int` size)
- 🚀 Program entry point (`main` method)
- 🏗️ Object creation with `new` keyword
- ❌ Non-features of Java (no pointer arithmetic!)
- 📦 Default imported packages (`java.lang`)

---

## 🗂️ Project Structure

```
miniproject/
│
├── miniproject.java       # Main source file
└── README.md              # You're reading this!
```

---

## 🚀 Getting Started

### Prerequisites

Make sure you have **Java JDK 8+** installed.

```bash
java -version
```

### Compile

```bash
javac miniproject.java
```

### Run

```bash
java miniproject
```

---

## 🖥️ Sample Output

```
==================================
      JAVA QUIZ APPLICATION
==================================

1. What is the size of int in Java?
A. 8 bit
B. 16 bit
C. 32 bit
D. 64 bit
Enter your answer (A/B/C/D): C
✔ Correct!

...

==================================
             RESULT
==================================
Your Score: 4 out of 5
Percentage: 80%
Excellent performance! 🎉
```

---

## 🧩 OOP Concepts Applied

Although this is a console-based project, it lays the foundation for OOP design:

- **Encapsulation** — Data (questions, options, answers) is bundled within the class
- **Abstraction** — The quiz logic is abstracted into a clean loop
- **Modularity** — Easy to extend with more questions or a `Question` class
- **Scalability** — Can be refactored into multiple classes (Quiz, Question, Player)

---

## 🔧 Future Improvements

- [ ] Refactor with a `Question` class (full OOP model)
- [ ] Add a `Player` class to track name and history
- [ ] Shuffle questions randomly on each run
- [ ] Add difficulty levels (Easy / Medium / Hard)
- [ ] Save high scores to a file
- [ ] Build a GUI version with JavaFX

---

## 👨‍💻 Author

Built with ☕ and curiosity as part of a Java mini project.  
Feel free to fork, extend, and make it your own!

---

## 📄 License

This project is open-source and free to use for learning purposes.

---

*"The best way to learn Java is to write Java."* 💡
