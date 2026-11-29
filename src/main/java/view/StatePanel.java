package view;

import controller.Controller;
import physics.SimulationState;
import utils.*;
import java.awt.*;

public class StatePanel extends CardPanel {

    CustomButton startBtn, pauseBtn, resetBtn;

    Controller controller;

    public StatePanel(Controller controller) {

        this.controller = controller;

        super(
                SimColors.statePanelBg,
                SimColors.border,
                2, 2, 0, 2,
                5, 5, 5, 5
        );
        setPreferredSize(new Dimension(0, 45));
        setLayout(new FlowLayout(FlowLayout.LEADING, 10, 0));

        addButtons();

    }

    private void addButtons() {

        startBtn = new CustomButton("START", SimFonts.button, SimColors.button, SimColors.buttonHover, SimColors.button.darker(), SimColors.buttonFont);
        pauseBtn = new CustomButton("PAUSE", SimFonts.button, SimColors.button, SimColors.buttonHover, SimColors.button.darker(), SimColors.buttonFont);
        resetBtn = new CustomButton("RESET", SimFonts.button, SimColors.button, SimColors.buttonHover, SimColors.button.darker(), SimColors.buttonFont);

        updateBtn();

        startBtn.addActionListener(e -> {
            controller.startSim();
            updateBtn();
        });

        pauseBtn.addActionListener(e -> {
            controller.pauseSim();
            updateBtn();
        });

        resetBtn.addActionListener(e -> {
            controller.resetSim();
            updateBtn();
        });

        add(startBtn);
        add(pauseBtn);
        add(resetBtn);

    }

    public void updateBtn() {

        SimulationState simulationState = controller.getSimulationState();
        
        if(simulationState == SimulationState.READY) {
            startBtn.setEnabled(true);
            pauseBtn.setEnabled(false);
            resetBtn.setEnabled(false);
        }

        if(simulationState == SimulationState.RUNNING) {
            startBtn.setEnabled(false);
            pauseBtn.setEnabled(true);
            resetBtn.setEnabled(true);
        }

        if(simulationState == SimulationState.PAUSED) {
            startBtn.setEnabled(true);
            pauseBtn.setEnabled(false);
            resetBtn.setEnabled(true);
        }

        if(simulationState == SimulationState.PROJECTILE_LANDED) {
            startBtn.setEnabled(false);
            pauseBtn.setEnabled(false);
            resetBtn.setEnabled(true);
        }

    }

}