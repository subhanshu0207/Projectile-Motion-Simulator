package controller;

import physics.*;
import javax.swing.Timer;
import view.SimPanel;

public class Controller {

    private Physics physics;

    private SimPanel simPanel;

    private Timer timer;

    public Controller(Physics physics, SimPanel simPanel) {
        this.physics = physics;
        this.simPanel = simPanel;
    }

    public void startSim() {
        physics.getTime().resume();
        physics.setSimulationState(SimulationState.RUNNING);
        timer.start();
        simPanel.repaint();
    }

    public void pauseSim() {
        physics.getTime().pause();
        physics.setSimulationState(SimulationState.PAUSED);
        timer.stop();
        simPanel.repaint();
    }

    public void resetSim() {
        physics.reset();
        physics.setSimulationState(SimulationState.READY);
        timer.stop();
        simPanel.repaint();
    }

    public SimulationState getSimulationState() {
        return physics.getSimulationState();
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }

}