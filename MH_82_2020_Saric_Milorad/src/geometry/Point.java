package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Point extends Shape {

    private int x;
    private int y;

    public Point() {
        super();
    }

    public Point(int x, int y) {
        super();
        this.x = x;
        this.y = y;
    }

    public Point(int x, int y, boolean selected) {
        this(x, y);
        this.selected = selected;
    }

    public Point(int x, int y, boolean selected, Color edgeColor) {
        this(x, y, selected);
        setEdgeColor(edgeColor);  // koristi seter iz Shape
    }

    public double distance(Point p) {
        int dx = x - p.x;
        int dy = y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(getEdgeColor()); // koristi boju iz Shape
        g.drawLine(x - 3, y, x + 3, y);
        g.drawLine(x, y - 3, x, y + 3);
    }

    @Override
    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void moveBy(int byX, int byY) {
        x += byX;
        y += byY;
    }

    @Override
    public boolean contains(int x, int y) {
        return distance(new Point(x, y)) <= 2;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Point) {
            Point temp = (Point) o;
            return x == temp.getX() && y == temp.getY();
        }
        return false;
    }

    @Override
    public int compareTo(Shape o) {
        if (o instanceof Point) {
            Point coordinateStart = new Point(0, 0);
            Point temp = (Point) o;
            return (int) (this.distance(coordinateStart) - temp.distance(coordinateStart));
        }
        return 0;
    }

    // Getteri i setteri

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
