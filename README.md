# Stack-Based Calculator (Java)

A GUI-based Stack Calculator implemented in Java as part of a **Data Structures course project** during the **third semester** of undergraduate study.

---

## 📌 Project Overview

This project demonstrates the practical application of the **stack data structure** through a calculator implemented using **Java Swing**.  
Unlike conventional infix calculators, this calculator follows a **stack-based evaluation model**, where operands are pushed onto a stack and operations are performed using stack pop operations.

---

## 🧠 Data Structure Used

### Stack (`Stack<Double>`)
- Push operations for operands and results  
- Pop operations for arithmetic evaluation  
- Handles operator execution using **LIFO (Last In, First Out)** principle  

This project focuses on understanding and visualizing stack behavior in a real-time application.

---

## 🛠 Tech Stack

- **Language:** Java  
- **Core Concepts:**
  - Stack Data Structure  
  - Object-Oriented Programming  
  - Event Handling  
  - Exception Handling  
- **GUI Library:** Java Swing  
- **IDE:** Visual Studio Code  
- **Platform:** Windows  

---

## ⚙️ Features

- Stack-based arithmetic evaluation  
- Graphical user interface using Java Swing  
- Real-time stack visualization  
- Supports addition, subtraction, multiplication, and division  
- Input validation and error handling  
- Division-by-zero protection  
- Clear input and controlled exit option  

---

## 📂 Project Structure

stack-based-calculator-java/
├── src/
│ └── SimpleCalculator.java
├── README.md
└── .gitignore


---

## ▶️ How to Run

Ensure that **Java JDK 17 or later** is installed and available in the system PATH.  
Navigate to the `src` directory, compile the program, and run it using the following commands:

cd src
javac SimpleCalculator.java
java SimpleCalculator

## 🧮 How the Calculator Works

Enter a number and press = to push it onto the stack
Enter another number and press =
Enter an operator (+, -, *, /) and press =
The calculator pops the top two values from the stack, applies the operation, and pushes the result back onto the stack
This approach reflects stack-based computation, not traditional infix expression evaluation.

## 🎓 Learning Outcomes

Practical understanding of the Stack data structure
Implementation of stack operations in a real-world use case
Event-driven programming using Java Swing
Handling user input and runtime exceptions
Visualizing stack behavior through a GUI application

## 📌 Academic Note

This project was developed as an individual Data Structures course project during the third semester.
The objective was to apply stack concepts in an interactive and visual manner rather than building a production-level calculator.

## 👤 Author

Avishka Jindal
B.Tech (Artificial Intelligence & Machine Learning)
Third Semester – Data Structures
