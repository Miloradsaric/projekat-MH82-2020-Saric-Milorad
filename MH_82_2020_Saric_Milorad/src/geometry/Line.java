package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Line extends Shape {

    private Point startPoint;
    private Point endPoint;

    public Line() {}

    public Line(Point startPoint, Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    public Line(Point startPoint, Point endPoint, boolean selected) {
        this(startPoint, endPoint);
        this.selected = selected;
    }

    public double length() {
        return startPoint.distance(endPoint);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(edgeColor);
        g.drawLine(startPoint.getX(), startPoint.getY(),
                   endPoint.getX(), endPoint.getY());
    }

    @Override
    public void moveTo(int x, int y) {
        int dx = x - startPoint.getX();
        int dy = y - startPoint.getY();
        startPoint.moveBy(dx, dy);
        endPoint.moveBy(dx, dy);
    }

    @Override
    public void moveBy(int byX, int byY) {
        startPoint.moveBy(byX, byY);
        endPoint.moveBy(byX, byY);
    }

    @Override
    public boolean contains(int x, int y) {
        Point click = new Point(x, y);
        double dist = Math.abs(startPoint.distance(click) + endPoint.distance(click) - length());
        return dist <= 2.0;
    }

    @Override
    public String toString() {
        return "(" + startPoint.getX() + ", " + startPoint.getY() +
                ") --> (" + endPoint.getX() + ", " + endPoint.getY() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Line) {
            Line temp = (Line) o;
            return startPoint.equals(temp.getStartPoint()) &&
                   endPoint.equals(temp.getEndPoint());
        }
        return false;
    }

    @Override
    public int compareTo(Shape o) {
        if (o instanceof Line) {
            Line temp = (Line) o;
            return (int) (this.length() - temp.length());
        }
        return 0;
    }

    public Point getStartPoint() {
        return startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }

    public void setStartPoint(Point startPoint) {
        this.startPoint = startPoint;
    }

    public void setEndPoint(Point endPoint) {
        this.endPoint = endPoint;
    }
}
