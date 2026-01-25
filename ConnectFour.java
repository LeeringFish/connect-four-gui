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

    public ConnectFour() {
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
                    int colNum = cell.getColumnNum();
                    int freeRowIndex = getNextFreeCell(colNum);
                    if (freeRowIndex < 0) {
                        return;
                    }

                    board[freeRowIndex][colNum].setText(turn);

                    firstFreeCells.put(colNum, freeRowIndex - 1);
                    nextTurn();
                });

                board[i][j] = cell;
                gridPanel.add(cell);
            }
        }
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