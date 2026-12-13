package utils;

import java.awt.*;
import java.awt.geom.Line2D;
import org.scilab.forge.jlatexmath.TeXIcon;
import physics.Vector;

import javax.swing.*;

public class VectorRenderer {

    public static void drawVector(
            Graphics2D g2,
            Color color,
            Stroke stroke,
            Vector vector,
            TeXIcon legend,
            double tx, double ty,
            double arrowHeadLength, double ppm
    ) {

        if(vector.getMagnitude() < 0.01) return;

        Graphics2D g = (Graphics2D) g2.create();

        try {
            g.setColor(color);
            g.setStroke(stroke);

            g.translate(tx, ty);

            double magnitude = ppm * vector.getMagnitude();
            double angle = vector.getAngle();

            double x = magnitude * Math.cos(angle);
            double y = magnitude * Math.sin(angle);

            // Vector shaft
            g.draw(new Line2D.Double(0, 0, x, -y));

            // Arrowhead
            double alpha = Math.toRadians(45);

            double x1 = x - arrowHeadLength * Math.cos(angle - alpha);
            double y1 = y - arrowHeadLength * Math.sin(angle - alpha);

            double x2 = x - arrowHeadLength * Math.cos(angle + alpha);
            double y2 = y - arrowHeadLength * Math.sin(angle + alpha);

            g.draw(new Line2D.Double(x, -y, x1, -y1));
            g.draw(new Line2D.Double(x, -y, x2, -y2));

            //Legend
            g.rotate(-angle);

            legend.setForeground(color);

            legend.paintIcon(
                    null, g,
                    (int)(Math.hypot(x, -y)), -(int)(legend.getIconHeight() / 2.0)
            );

        } finally {
            g.dispose();
        }
    }

}