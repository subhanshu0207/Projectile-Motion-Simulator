package utils;

import javax.swing.*;
import java.awt.*;

public class CardPanel extends JPanel {

    public CardPanel(
            Color bg,
            Color borderCol,
            int borderTop, int borderLeft, int borderBottom, int borderRight,
            int top, int left, int bottom, int right
    ) {
        setBackground(bg);
        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(borderTop, borderLeft, borderBottom, borderRight, borderCol),
                        BorderFactory.createEmptyBorder(top, left, bottom, right)
                )
        );
    }

}
