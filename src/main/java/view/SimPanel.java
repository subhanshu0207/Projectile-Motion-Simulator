package view;

import physics.Physics;
import utils.*;
import java.awt.*;
import java.awt.geom.*;

public class SimPanel extends CardPanel {

    private final Physics physics;

    private final double ppm = 20;

    public SimPanel(Physics physics) {
        super(
                SimColors.simPanelBg,
                SimColors.border,
                10,10,10, 10
        );

        this.physics = physics;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Insets insets = getInsets();

        double groundHeight = 50;

        //Drawing ground
        g2.translate(insets.left, (getHeight() - insets.bottom - groundHeight));
        drawGround(g2);
        g2.translate(-insets.left, -(getHeight() - insets.bottom - groundHeight));

        //Translating origin as the center of ball
        double offset = 50;
        double originX = insets.left + offset;
        double originY = getHeight() - insets.bottom - groundHeight - ppm * (physics.getBallRadius());
        g2.translate(originX, originY);

        //Drawing the ball
        drawBall(g2);

        //Drawing the tower
        drawTower(g2);

        //Drawing origin(temp)
        g2.setColor(Color.red);
        g2.fill(new Ellipse2D.Double(
                -2.5, -2.5,
                5, 5
        ));

        //Drawing position(temp)
        g2.setColor(Color.green);
        g2.fill(new Ellipse2D.Double(
                ppm * physics.getPos()[0] - 2.5,ppm * (-physics.getPos()[1] - physics.getInitH()) - 2.5,
                5, 5
        ));

        //Translating back the origin as the upper left corner of the panel
        g2.translate(-originX, -originY);

    }

    private void drawGround(Graphics2D g2) {

        //Drawing ground
        g2.setStroke(new BasicStroke(3.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(SimColors.ground);
        Insets insets = getInsets();

        g2.draw(new Line2D.Double(
                0,0,
                getWidth() - insets.right * 2,0
        ));

        //Drawing dashes below ground
        g2.setStroke(new BasicStroke());
        double dashLengthX = 10.0;
        double dashLengthY = 10.0;
        for(double i = 0 ; i <= getWidth() - insets.right * 2 - dashLengthX ; i += dashLengthX) {
            g2.draw(new Line2D.Double(
                    i, dashLengthY,
                    (i + dashLengthX), 0
            ));
        }

    }

    private void drawBall(Graphics2D g2) {

        g2.setColor(SimColors.ball);
        double r = physics.getBallRadius();

        g2.fill(new Ellipse2D.Double(
                ppm * (physics.getPos()[0] - r), ppm * (-physics.getPos()[1] - r - physics.getInitH()),
                (2 * ppm * r), (2 * ppm * r)
        ));

    }

    private void drawTower(Graphics2D g2) {

        g2.setColor(SimColors.tower);

        double towerHeight = physics.getInitH() * ppm;
        double towerWidth = 40;

        g2.fill(new RoundRectangle2D.Double(
                -towerWidth / 2, -towerHeight + physics.getBallRadius() * ppm,
                towerWidth, towerHeight,
                10, 10
        ));

    }

}