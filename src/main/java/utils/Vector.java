package utils;

import java.awt.*;
import java.awt.geom.Line2D;

public class Vector {

    double magnitude;
    double angle;

    public static void drawVector(
            Graphics2D g2,
            Color color,
            Stroke stroke,
            double x1, double y1,
            double x2, double y2,
            double arrowHeadLength
    ) {
        g2.setColor(color);
        g2.setStroke(stroke);

        g2.draw(new Line2D.Double(x1, y1, x2, y2));

        double arrowAngle = Math.toRadians(45);

        double angle = Math.atan2(y2 - y1, x2 - x1);

        double angle1 = angle + Math.PI - arrowAngle;
        double angle2 = angle + Math.PI + arrowAngle;

        double x3 = x2 + arrowHeadLength * Math.cos(angle1);
        double y3 = y2 + arrowHeadLength * Math.sin(angle1);

        double x4 = x2 + arrowHeadLength * Math.cos(angle2);
        double y4 = y2 + arrowHeadLength * Math.sin(angle2);

        g2.draw(new Line2D.Double(x2, y2, x3, y3));
        g2.draw(new Line2D.Double(x2, y2, x4, y4));
    }

    public double getMagnitude() {
        return magnitude;
    }

    public void setMagnitude(double magnitude) {
        this.magnitude = magnitude;
    }

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public Vector(double magnitude, double angle) {
        this.magnitude = magnitude;
        this.angle = angle;
    }

}
