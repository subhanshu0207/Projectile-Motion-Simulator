package view;

import controller.Controller;
import utils.CardPanel;
import utils.SimColors;
import utils.SliderPane;
import javax.swing.*;
import java.awt.*;

public class ControlPanel extends CardPanel {

    private Controller controller;

    private SliderPane initVelocity, initAngle, gravitationalAcc, initHeight, timeScale;

    private JCheckBox velocityVector, gravAccVector, velocityCompoVector;

    public ControlPanel(Controller controller) {

        this.controller = controller;

        super(
                SimColors.controlPanelBg,
                SimColors.border,
                2, 0, 2, 2,
                5, 5, 5, 5
        );

        setPreferredSize(new Dimension(250, 0));
        setLayout(new FlowLayout(FlowLayout.LEADING, 5, 7));

        addComponents();

    }

    private void addComponents() {
        addParameterControls();
        addVectorControls();
    }

    private void addParameterControls() {

        JLabel parameterControlsLabel = new JLabel("PARAMETER CONTROLS");
        parameterControlsLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        parameterControlsLabel.setForeground(new Color(150, 150, 150));

        add(parameterControlsLabel);

        Dimension sliderPaneDim = new Dimension(238, 60);

        initVelocity = new SliderPane(
                sliderPaneDim,
                getBackground(), SimColors.initVelocity, SimColors.initVelocity, SimColors.initVelocity, SimColors.initVelocity.darker(), SimColors.sliderTrack,
                "Monospaced",
                "Initial Velocity(u)", "m/s",
                0, 250, 100,
                .1
        );
        initVelocity.addAction(e -> {
            controller.setInitialVelocity(initVelocity.getSliderValue());
            initVelocity.updateValueLabel();
            initVelocity.repaint();
        });

        initAngle = new SliderPane(
                sliderPaneDim,
                getBackground(), SimColors.initAngle, SimColors.initAngle, SimColors.initAngle, SimColors.initAngle.darker(), SimColors.sliderTrack,
                "Monospaced",
                "Launch Angle(θ)", "°",
                -90, 90, 45,
                1
        );
        initAngle.addAction(e -> {
            controller.setInitialAngle(initAngle.getSliderValue());
            initAngle.updateValueLabel();
            initAngle.repaint();
        });

        gravitationalAcc = new SliderPane(
                sliderPaneDim,
                getBackground(), SimColors.gravAcc, SimColors.gravAcc, SimColors.gravAcc, SimColors.gravAcc.darker(), SimColors.sliderTrack,
                "Monospaced",
                "Gravitational Acc.(g)", "m/s²",
                20, 200, 98,
                .1
        );
        gravitationalAcc.addAction(e -> {
            controller.setGravAcc(gravitationalAcc.getSliderValue());
            gravitationalAcc.updateValueLabel();
            gravitationalAcc.repaint();
        });

        initHeight = new SliderPane(
                sliderPaneDim,
                getBackground(), SimColors.height, SimColors.height, SimColors.height, SimColors.height.darker(), SimColors.sliderTrack,
                "Monospaced",
                "Height(h)", "m",
                0, 200, 0,
                .1
        );
        initHeight.addAction(e -> {
            controller.setInitialHeight(initHeight.getSliderValue());
            initHeight.updateValueLabel();
            initHeight.repaint();
        });

        timeScale = new SliderPane(
                sliderPaneDim,
                getBackground(), SimColors.timeScale, SimColors.timeScale, SimColors.timeScale, SimColors.timeScale.darker(), SimColors.sliderTrack,
                "Monospaced",
                "Time Scale(T×)", "×",
                1, 15, 10,
                .1
        );
        timeScale.addAction(e -> {
            controller.setTimeScale(timeScale.getSliderValue());
            timeScale.updateValueLabel();
            timeScale.repaint();
        });

        add(initVelocity);
        add(initAngle);
        add(gravitationalAcc);
        add(initHeight);
        add(timeScale);

    }

    private void addVectorControls() {

        JLabel vectorControlsLabel = new JLabel("VECTOR CONTROLS");
        vectorControlsLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        vectorControlsLabel.setForeground(new Color(150, 150, 150));

        add(vectorControlsLabel);

        velocityCompoVector = getCheckBox("Velocity Components(vx & vy)", SimColors.velocityComp);
        velocityCompoVector.setSelected(true);
        controller.showVelocityCompoVectors(true);
        velocityCompoVector.addChangeListener(e -> controller.showVelocityCompoVectors(velocityCompoVector.isSelected()));

        velocityVector = getCheckBox("Resultant Velocity(v)", SimColors.initVelocity);
        velocityVector.addChangeListener(e -> controller.showVelocityNetVectors(velocityVector.isSelected()));

        gravAccVector = getCheckBox("Gravitational Acc.(g)", SimColors.gravAcc);
        gravAccVector.addChangeListener(e -> controller.showGravVectors(gravAccVector.isSelected()));

        add(velocityCompoVector);
        add(velocityVector);
        add(gravAccVector);

    }

    private JCheckBox getCheckBox(String label, Color fontCol) {

        JCheckBox jCheckBox = new JCheckBox(label);
        jCheckBox.setSelected(false);
        jCheckBox.setFocusable(false);
        jCheckBox.setBackground(getBackground());
        jCheckBox.setForeground(fontCol);
        jCheckBox.setFont(new Font("Monospaced", Font.BOLD, 11));

        return jCheckBox;

    }

}