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

    public void setInitialVelocity(double initialVelocity) {
        physics.setInitU(initialVelocity);
        physics.reset();
        simPanel.repaint();
    }

    public void setInitialAngle(double initialAngle) {
        physics.setInitAngle(Math.toRadians(initialAngle));
        physics.reset();
        simPanel.repaint();
    }

    public void setInitialHeight(double initialHeight) {
        physics.setInitH(initialHeight);
        physics.reset();
        simPanel.repaint();
    }

    public void setGravAcc(double gravAcc) {
        physics.setG(gravAcc);
        physics.reset();
        simPanel.repaint();
    }

    public void setTimeScale(double timeScale) {
        physics.setTimeScale(timeScale);
        simPanel.repaint();
    }

    public void showVelocityCompoVectors(boolean showVelocityCompoVectors) {
        simPanel.setShowVelocityCompoVector(showVelocityCompoVectors);
        simPanel.repaint();
    }

    public void showVelocityNetVectors(boolean showVelocityNetVectors) {
        simPanel.setShowVelocityNetVector(showVelocityNetVectors);
        simPanel.repaint();
    }

    public void showGravVectors(boolean showGravVectors) {
        simPanel.setShowGravVector(showGravVectors);
        simPanel.repaint();
    }

    public SimulationState getSimulationState() {
        return physics.getSimulationState();
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }
    
}