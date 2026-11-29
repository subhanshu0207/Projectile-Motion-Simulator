package view;

import controller.Controller;
import physics.Physics;
import javax.swing.*;
import java.awt.BorderLayout;

public class SimFrame extends JFrame {
    public SimFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setTitle("Projectile Motion Simulator");

        Physics physics = new Physics(20, Math.toRadians(45),9.81,0,.6,1);
        SimPanel simPanel = new SimPanel(physics);
        Controller controller = new Controller(physics, simPanel);

        StatePanel statePanel = new StatePanel(controller);

        Timer timer = new Timer(8, e -> {
            physics.update();
            statePanel.updateBtn();
            simPanel.repaint();
        });

        controller.setTimer(timer);

        add(simPanel);
        add(statePanel, BorderLayout.NORTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
