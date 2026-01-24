package four;

import javax.swing.*;

public class Cell extends JButton {
    private final int columnNum;

    public Cell(String text, int colNum) {
        super(" ");
        setFocusPainted(false);
        setName("Button" + text);
        columnNum = colNum;
    }

    public int getColumnNum() {
        return columnNum;
    }
}
