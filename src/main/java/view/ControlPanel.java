package view;

import utils.CardPanel;
import utils.SimColors;

public class ControlPanel extends CardPanel {

    public ControlPanel() {
        super(
                SimColors.controlPanelBg,
                SimColors.border,
                3, 0, 3, 3,
                5, 5, 5, 5
        );
    }

}
