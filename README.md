# Sudoku Solver GUI (Java Swing)
A desktop-based Sudoku Solver built using **Java Swing** and solved using the **Backtracking Algorithm**.
This project provides an interactive 9x9 Sudoku board where users can enter puzzle values and automatically compute the solution.

---
## Features

-  Interactive 9x9 Sudoku Grid
-  Keyboard Navigation (Arrow Keys)
-  Input Validation (Only digits 1–9 allowed)
-  Backtracking-based Solver
-  Reset Board Option
-  Clean and Simple GUI using Swing

---

## 🛠 Technologies Used

- Java
- Java Swing (GUI)
- AWT Event Handling
- Backtracking Algorithm

---

##  How It Works

The solver uses a **recursive backtracking approach**:

1. Find an empty cell.
2. Try digits 1–9.
3. Check if placing a digit is valid:
   - Not present in the same row
   - Not present in the same column
   - Not present in the same 3×3 subgrid
4. Recursively attempt to solve the rest of the board.
5. Backtrack if no valid digit works.

---

##  How to Run
- Compile
- Run

##  Project Structure
- SudokuSolver.GUI
- README.md

## Future Improvements
- Add solving animation
- Highlight invalid inputs
- Add dark mode theme
- Load predefined sample puzzles
- Improve UI with 3x3 box styling

---

## 👩‍💻 Author

Maureen  
Engineering Student | Java Developer | Exploring Problem Solving & GUI Development
