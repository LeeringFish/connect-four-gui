package four;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConnectFour extends JFrame {
    private String turn;

    public ConnectFour() {
        turn = "X";

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);
        setTitle("Connect Four");
        setLocationRelativeTo(null);

        createBoard();

        setLayout(new GridLayout(6, 7));
        setVisible(true);

    }


    private void createBoard() {
        for (int i = 6; i >= 1; i--) {
            for (char c = 'A'; c <= 'G'; c++) {
                Cell cell = new Cell(String.format("%c%d", c, i));
                cell.addActionListener(e -> {
                    cell.setText(turn);
                    nextTurn();
                });
                add(cell);
            }
        }
    }

    private void nextTurn() {
        if (turn.equals("X")) {
            turn = "O";
        } else {
            turn = "X";
        }
    }
}