package geometry;

import java.awt.Graphics;
import java.awt.Color;

public class Rectangle extends Shape {

    private Point upperLeft;
    private int height;
    private int width;

    public Rectangle() {}

    public Rectangle(Point upperLeft, int height, int width) {
        this.upperLeft = upperLeft;
        this.height = height;
        this.width = width;
    }

    public Rectangle(Point upperLeft, int height, int width, boolean selected) {
        this(upperLeft, height, width);
        this.selected = selected;
    }

    public int area() {
        return width * height;
    }

    public int circumference() {
        return 2 * height + 2 * width;
    }

    @Override
    public void draw(Graphics g) {
        // popuni unutrašnjost
        g.setColor(fillColor);
        g.fillRect(upperLeft.getX(), upperLeft.getY(), width, height);

        // iscrtaj ivicu
        g.setColor(edgeColor);
        g.drawRect(upperLeft.getX(), upperLeft.getY(), width, height);

        // ako je selektovan, nacrtaj okvir oko pravougaonika
        if (selected) {
            g.setColor(Color.BLUE);
            g.drawRect(upperLeft.getX() - 2, upperLeft.getY() - 2, width + 4, height + 4);
        }
    }

    @Override
    public void moveTo(int x, int y) {
        upperLeft.moveTo(x, y);
    }

    @Override
    public void moveBy(int byX, int byY) {
        upperLeft.moveBy(byX, byY);
    }

    public boolean contains(int x, int y) {
        return contains(new Point(x, y));
    }

    public boolean contains(Point p) {
        return (p.getX() >= upperLeft.getX() && p.getX() <= upperLeft.getX() + width)
            && (p.getY() >= upperLeft.getY() && p.getY() <= upperLeft.getY() + height);
    }

    @Override
    public String toString() {
        return "Upper left point: (" + upperLeft.getX() + ", " + upperLeft.getY() + "), width = "
                + width + ", height = " + height;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Rectangle) {
            Rectangle temp = (Rectangle) o;
            return width == temp.getWidth() && height == temp.getHeight()
                   && upperLeft.equals(temp.getUpperLeft());
        }
        return false;
    }

    @Override
    public int compareTo(Shape o) {
        if (o instanceof Rectangle) {
            Rectangle temp = (Rectangle) o;
            return this.area() - temp.area();
        }
        return 0;
    }

    // Getteri i setteri
    public Point getUpperLeft() {
        return upperLeft;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void setUpperLeft(Point upperLeft) {
        this.upperLeft = upperLeft;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
