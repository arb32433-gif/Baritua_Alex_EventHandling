# Baritua_Alex_EventHandling

> **Course:** Event Driven Programming  
> **Assignment:** Simple Java AWT GUI Application with Event Handling  
> **Author:** Alex Baritua

---

## 📋 Overview

A simple Java desktop application built with the **Abstract Window Toolkit (AWT)** that demonstrates fundamental event-driven programming concepts. The program prompts the user to enter their name and responds to button clicks with dynamic label updates.

---

## ✨ Features

- **Greet Button** — Reads the user's name from a text field and displays a personalized greeting
- **Clear Button** — Resets the text field and label back to the default state
- Clean, centered layout using `GridLayout` and `FlowLayout` panels

---

## 🖼️ Screenshots

### Before Clicking Any Button
![Before Click](Baritua_Alex_EventHandling/01_Before_Click.png)

### After Clicking Greet
![After Greet](Baritua_Alex_EventHandling/02_After_Greet.png)

### After Clicking Clear
![After Clear](Baritua_Alex_EventHandling/03_After_Clear.png)

---

## 🚀 How to Compile & Run

### Prerequisites
- Java JDK 8 or higher

### Steps

```bash
# 1. Compile the source file
javac Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java

# 2. Run the program
java -cp Baritua_Alex_EventHandling Baritua_Alex_EventHandling
```

---

## 📁 Project Structure

```
Baritua_Alex_EventHandling/
├── Baritua_Alex_EventHandling.java   # Main source file
├── 01_Before_Click.png               # Screenshot: initial state
├── 02_After_Greet.png                # Screenshot: after clicking Greet
└── 03_After_Clear.png                # Screenshot: after clicking Clear
Baritua_Alex_EventHandling_Explanation.md  # Detailed code explanation
Java_AWT_EventHandling_Assignment.md       # Original assignment specification
README.md                                  # This file
```

---

## 📖 Documentation

- [Code Explanation](Baritua_Alex_EventHandling_Explanation.md) — A detailed breakdown of the implementation: component initialization, layout hierarchy, and event listener logic.
- [Assignment Specification](Java_AWT_EventHandling_Assignment.md) — The original requirements given for this activity.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java AWT `Frame` | Top-level window container |
| Java AWT `Label` | Display instructions & greeting |
| Java AWT `TextField` | Accept user name input |
| Java AWT `Button` | Trigger Greet / Clear actions |
| `ActionListener` | Handle button click events |
| `WindowAdapter` | Handle window close event |
| `GridLayout` / `FlowLayout` | Arrange components cleanly |

---

*Submitted as part of the Event Driven Programming course activity.*
