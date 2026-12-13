package view;

import org.scilab.forge.jlatexmath.TeXIcon;
import physics.Physics;
import utils.*;
import java.awt.*;
import java.awt.geom.*;

public class SimPanel extends CardPanel {

    private final Physics physics;

    private final double ppm = 15;

    private boolean showGravVector, showVelocityCompoVector, showVelocityNetVector;

    private TeXIcon gravityLabel = Latex.convertToTeXIcon("\\vec{a_y}", 15);
    private TeXIcon vxLabel = Latex.convertToTeXIcon("\\vec{v_x}", 15);
    private TeXIcon vyLabel = Latex.convertToTeXIcon("\\vec{v_y}", 15);
    private TeXIcon vNetLabel = Latex.convertToTeXIcon("\\vec{v_{net}}", 15);

    public SimPanel(Physics physics) {
        super(
                SimColors.simPanelBg,
                SimColors.border,
                2, 2, 2, 2,
                10,10,10, 10
        );

        this.physics = physics;

        showGravVector = showVelocityCompoVector = showVelocityNetVector = false;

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
        double originY = getHeight() - insets.bottom - groundHeight - ppm * (physics.getBallRadius() + physics.getInitH());
        g2.translate(originX, originY);

        //Drawing the tower
        drawTower(g2);

        //Drawing the ball
        drawBall(g2);

        //Drawing Vectors
        drawVectors(g2);

        //Drawing origin(temp)
        g2.setColor(Color.red);
        g2.fill(new Ellipse2D.Double(
                -2.5, -2.5,
                5, 5
        ));

        //Drawing position(temp)
        g2.setColor(Color.green);
        g2.fill(new Ellipse2D.Double(
                ppm * physics.getPos()[0] - 2.5,ppm * -physics.getPos()[1] - 2.5,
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
                ppm * (physics.getPos()[0] - r), ppm * (-physics.getPos()[1] - r),
                (2 * ppm * r), (2 * ppm * r)
        ));

    }

    private void drawTower(Graphics2D g2) {

        g2.setColor(SimColors.tower);

        double towerHeight = physics.getInitH() * ppm;
        double towerWidth = 40;

        g2.fill(new RoundRectangle2D.Double(
                -towerWidth / 2, physics.getBallRadius() * ppm,
                towerWidth, towerHeight,
                10, 10
        ));

    }

    private void drawVectors(Graphics2D g2) {

        if(showGravVector)
            drawGravityVector(g2);
        if(showVelocityCompoVector) {
            drawVelocityXVector(g2);
            drawVelocityYVector(g2);
        }
        if(showVelocityNetVector)
            drawVelocityNetVector(g2);

    }

    private void drawGravityVector(Graphics2D g2) {

        VectorRenderer.drawVector(
                g2,
                SimColors.gravAcc,
                new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
                physics.getGravity(), gravityLabel,
                (physics.getPos()[0] * ppm), (-physics.getPos()[1] * ppm),
                5, ppm / 4
        );

    }

    private void drawVelocityXVector(Graphics2D g2) {

        VectorRenderer.drawVector(
                g2,
                SimColors.velocityComp,
                new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
                physics.getVelocityX(), vxLabel,
                (physics.getPos()[0] * ppm), (-physics.getPos()[1] * ppm),
                5, ppm / 4
        );

    }

    private void drawVelocityYVector(Graphics2D g2) {

        VectorRenderer.drawVector(
                g2,
                SimColors.velocityComp,
                new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
                physics.getVelocityY(), vyLabel,
                (physics.getPos()[0] * ppm), (-physics.getPos()[1] * ppm),
                5, ppm / 4
        );

    }

    private void drawVelocityNetVector(Graphics2D g2) {

        VectorRenderer.drawVector(
                g2,
                SimColors.initVelocity,
                new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND),
                physics.getVelocityNet(), vNetLabel,
                (physics.getPos()[0] * ppm), (-physics.getPos()[1] * ppm),
                5, ppm / 4
        );

    }


    public void setShowGravVector(boolean showGravVector) {
        this.showGravVector = showGravVector;
    }

    public void setShowVelocityCompoVector(boolean showVelocityCompoVector) {
        this.showVelocityCompoVector = showVelocityCompoVector;
    }

    public void setShowVelocityNetVector(boolean showVelocityNetVector) {
        this.showVelocityNetVector = showVelocityNetVector;
    }
}