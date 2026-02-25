import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SudokuSolverGUI {
    private JFrame frame;
    private JTextField[][] cells;
    private JButton solveButton, resetButton;
    private int[][] sudoku;

    public SudokuSolverGUI() {
        // Creating the main frame
        frame = new JFrame("Sudoku Solver");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Creating the 9x9 grid panel
        JPanel gridPanel = new JPanel(new GridLayout(9, 9));
        gridPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        cells = new JTextField[9][9];
        sudoku = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j] = new JTextField(1);
                cells[i][j].setHorizontalAlignment(JTextField.CENTER);
                cells[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                cells[i][j].setBorder(BorderFactory.createLineBorder(Color.GRAY));
                addKeyListener(cells[i][j], i, j);
                gridPanel.add(cells[i][j]);
            }
        }

        // Creating buttons
        solveButton = new JButton("Solve");
        resetButton = new JButton("Reset");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(solveButton);
        buttonPanel.add(resetButton);

        // Adding components to frame
        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Button functionality
        solveButton.addActionListener(e -> {
            getInput();
            if (sudokuSolver(0, 0)) {
                updateBoard();
            } else {
                JOptionPane.showMessageDialog(frame, "No solution exists!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        resetButton.addActionListener(e -> clearBoard());

        frame.setVisible(true);
    }

    // Adding key navigation for better UX
    private void addKeyListener(JTextField field, int row, int col) {
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                if (key == KeyEvent.VK_LEFT && col > 0) {
                    cells[row][col - 1].requestFocus();
                } else if (key == KeyEvent.VK_RIGHT && col < 8) {
                    cells[row][col + 1].requestFocus();
                } else if (key == KeyEvent.VK_UP && row > 0) {
                    cells[row - 1][col].requestFocus();
                } else if (key == KeyEvent.VK_DOWN && row < 8) {
                    cells[row + 1][col].requestFocus();
                }
            }
        });
    }

    // Reading input values from the GUI
    private void getInput() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                String text = cells[i][j].getText();
                if (!text.isEmpty() && text.matches("[1-9]")) {
                    sudoku[i][j] = Integer.parseInt(text);
                } else {
                    sudoku[i][j] = 0;
                }
            }
        }
    }

    // Updating the GUI with solved values
    private void updateBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setText(String.valueOf(sudoku[i][j]));
                cells[i][j].setBackground(Color.LIGHT_GRAY);
            }
        }
    }

    // Clearing the board
    private void clearBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setText("");
                cells[i][j].setBackground(Color.WHITE);
                sudoku[i][j] = 0;
            }
        }
    }

    // Checking if placing a digit is valid
    private boolean isSafe(int row, int col, int digit) {
        for (int i = 0; i < 9; i++) {
            if (sudoku[i][col] == digit || sudoku[row][i] == digit) {
                return false;
            }
        }
        int sr = (row / 3) * 3, sc = (col / 3) * 3;
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (sudoku[i][j] == digit) {
                    return false;
                }
            }
        }
        return true;
    }

    // Solving Sudoku using backtracking
    private boolean sudokuSolver(int row, int col) {
        if (row == 9) return true;
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col == 8) ? 0 : col + 1;
        if (sudoku[row][col] != 0) {
            return sudokuSolver(nextRow, nextCol);
        }
        for (int digit = 1; digit <= 9; digit++) {
            if (isSafe(row, col, digit)) {
                sudoku[row][col] = digit;
                if (sudokuSolver(nextRow, nextCol)) {
                    return true;
                }
                sudoku[row][col] = 0; // Backtrack
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SudokuSolverGUI::new);
    }
}