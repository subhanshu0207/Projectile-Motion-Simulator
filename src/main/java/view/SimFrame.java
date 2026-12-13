package view;

import controller.Controller;
import physics.Physics;
import javax.swing.*;
import java.awt.BorderLayout;

public class SimFrame extends JFrame {
    public SimFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Projectile Motion Simulator");

        Physics physics = new Physics(10, Math.toRadians(45),9.8,0,.6,1);
        SimPanel simPanel = new SimPanel(physics);
        Controller controller = new Controller(physics, simPanel);

        ControlPanel controlPanel = new ControlPanel(controller);
        StatePanel statePanel = new StatePanel(controller);

        Timer timer = new Timer(8, e -> {
            physics.update();
            statePanel.updateBtn();
            simPanel.repaint();
        });

        controller.setTimer(timer);

        add(simPanel);
        add(statePanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.EAST);

        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
}
