package four;

import javax.swing.*;
import java.awt.*;

public class ConnectFour extends JFrame {
    public ConnectFour() {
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
                add(new Cell(String.format("%c%d", c, i)));
            }
        }
    }
}