import view.SimFrame;

import javax.swing.SwingUtilities;

public class ProjectileSimulation {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimFrame::new);
    }
}
