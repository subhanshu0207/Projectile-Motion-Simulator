package controller;

import physics.*;
import javax.swing.Timer;
import view.SimPanel;

public class Controller {

    private Physics physics;

    private Timer timer;

    private SimPanel simPanel;

    public Controller(Physics physics, SimPanel simPanel) {
        this.physics = physics;
        this.simPanel = simPanel;

        timer = new Timer(8, e -> {
            physics.update();
            simPanel.repaint();
        });
    }

    public void startSim() {
        physics.getTime().resume();
        timer.start();
        simPanel.repaint();
    }

    public void pauseSim() {
        physics.getTime().pause();
        timer.stop();
        simPanel.repaint();
    }

    public void resetSim() {
        physics.reset();
        timer.stop();
        simPanel.repaint();
    }

    public void exitSim() {
        System.exit(0);
    }

}
