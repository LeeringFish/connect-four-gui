package four;

import javax.swing.*;

public class Cell extends JButton {
    public Cell(String text) {
        super(text);
        setFocusPainted(false);
        setName("Button" + text);
    }
}
