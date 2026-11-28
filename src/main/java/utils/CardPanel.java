package utils;

import javax.swing.*;
import java.awt.*;

public class CardPanel extends JPanel {

    public CardPanel(
            Color bg,
            Color borderCol,
            int top, int left, int bottom, int right
    ) {
        setBackground(bg);
        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(borderCol, 10),
                        BorderFactory.createEmptyBorder(top, left, bottom, right)
                )
        );
    }

}
