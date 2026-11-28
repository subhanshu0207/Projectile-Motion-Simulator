import controller.Controller;
import physics.Physics;
import view.*;
import javax.swing.*;

public class SimFrame extends JFrame {
    SimFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setTitle("Projectile Motion Simulator");

        Physics physics = new Physics(10, Math.toRadians(45),10,0,.6,1);
        SimPanel simPanel = new SimPanel(physics);
        Controller controller = new Controller(physics, simPanel);
        //controller.startSim();

        add(simPanel);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
