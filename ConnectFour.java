package four;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ConnectFour extends JFrame {
    private String turn;
    private final Cell[][] board;
    private final Map<Integer, Integer> firstFreeCells;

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
        setLocationRelativeTo(null);

        createBoard();

        setLayout(new GridLayout(6, 7));
        setVisible(true);

    }


    private void createBoard() {
        for (int row = 6, i = 0; row >= 1; row--, i++) {
            int j = 0;
            for (char col = 'A'; col <= 'G'; col++, j++) {
                Cell cell = new Cell(String.format("%c%d", col, row), j);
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
                add(cell);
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