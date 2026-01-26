package four;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ConnectFour extends JFrame {
    private String turn;
    private final Cell[][] board;
    private final Map<Integer, Integer> firstFreeCells;
    private final JPanel gridPanel;
    boolean gameRunning;

    public ConnectFour() {
        gameRunning = true;
        turn = "X";
        board = new Cell[6][7];
        firstFreeCells = new HashMap<>();
        for (int i = 0; i < 7; i++) {
            firstFreeCells.put(i, 5);
        }

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);
        setTitle("Connect Four");

        setLayout(new BorderLayout());

        gridPanel = new JPanel(new GridLayout(6, 7));
        createBoard();

        JButton resetButton = new JButton("Reset");
        resetButton.setName("ButtonReset");
        resetButton.addActionListener(e -> resetBoard());
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(resetButton);

        add(gridPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);

    }


    private void createBoard() {
        for (int row = 6, i = 0; row >= 1; row--, i++) {
            int j = 0;
            for (char col = 'A'; col <= 'G'; col++, j++) {
                Cell cell = new Cell(String.format("%c%d", col, row), j);
                cell.setBackground(Color.lightGray);
                cell.addActionListener(e -> {
                    if (gameRunning) {
                        int colNum = cell.getColumnNum();
                        int freeRowIndex = getNextFreeCell(colNum);
                        if (freeRowIndex < 0) {
                            return;
                        }

                        board[freeRowIndex][colNum].setText(turn);

                        firstFreeCells.put(colNum, freeRowIndex - 1);

                        if (checkForWin()) {
                            gameRunning = false;
                        }

                        nextTurn();
                    }

                });

                board[i][j] = cell;
                gridPanel.add(cell);
            }
        }
    }

    private boolean checkForWin() {
        return checkRows() || checkColumns() || checkDiagonals();
    }

    private boolean checkRows() {
        for (int row = 0; row < 6; row++) {
            int inARow = 0;
            String currentPlayer = "";

            for (int col = 0; col < 7; col++) {
                String text = board[row][col].getText();

                if (text.equals(" ")) {
                    inARow = 0;
                    currentPlayer = "";
                    continue;
                }

                if (text.equals(currentPlayer)) {
                    inARow++;
                } else {
                    currentPlayer = text;
                    inARow = 1;
                }

                if (inARow == 4) {
                    for (int i = 0; i < 4; i++) {
                        board[row][col - i].setBackground(Color.green);
                    }

                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkColumns() {
        for (int col = 0; col < 7; col++) {
            int inARow = 0;
            String currentPlayer = "";

            for (int row = 0; row < 6; row++) {
                String text = board[row][col].getText();

                if (text.equals(" ")) {
                    inARow = 0;
                    currentPlayer = "";
                    continue;
                }

                if (text.equals(currentPlayer)) {
                    inARow++;
                } else {
                    currentPlayer = text;
                    inARow = 1;
                }

                if (inARow == 4) {
                    for (int i = 0; i < 4; i++) {
                        board[row - i][col].setBackground(Color.green);
                    }

                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkDiagonals() {
        for (int row = 0; row <= 2; row++) {
            for (int col = 0; col < 7; col++) {
                String text = board[row][col].getText();

                if (text.equals(" ")) {
                    continue;
                }

                if (col >= 3 && checkLeft(text, row, col)) {
                    return true;
                }

                if (col <= 3 && checkRight(text, row, col)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkLeft(String player, int row, int col) {
        for (int i = 1; i <= 3; i++) {
            if (!player.equals(board[row + i][col - i].getText())) {
                return false;
            }
        }
            for (int i = 0; i <= 3; i++) {
                board[row + i][col - i].setBackground(Color.green);
            }

            return true;
    }

    private boolean checkRight(String player, int row, int col) {
        for (int i = 1; i <= 3; i++) {
            if (!player.equals(board[row + i][col + i].getText())) {
                return false;
            }
        }

        for (int i = 0; i <= 3; i++) {
            board[row + i][col + i].setBackground(Color.green);
        }

        return true;
    }

    private void resetBoard() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                Cell cell = board[row][col];
                cell.setText(" ");
                cell.setBackground(Color.lightGray);
                for (int i = 0; i < 7; i++) {
                    firstFreeCells.put(i, 5);
                }
                gameRunning = true;
                turn = "X";
            }
        }
    }

    private int getNextFreeCell(int colNum) {
        return firstFreeCells.get(colNum);
    }

    private void nextTurn() {
        if (turn.equals("X")) {
            turn = "O";
        } else {
            turn = "X";
        }
    }
}