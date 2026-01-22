package four;

import javax.swing.*;

public class Cell extends JButton {
    public Cell(String text) {
        super(" ");
        setFocusPainted(false);
        setName("Button" + text);
    }
}
