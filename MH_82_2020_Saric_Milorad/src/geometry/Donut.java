package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Donut extends Circle {

    private int innerRadius;

    public Donut() {}

    public Donut(Point center, int radius, int innerRadius) {
        super(center, radius);
        this.innerRadius = innerRadius;
    }

    public Donut(Point center, int radius, int innerRadius, boolean selected) {
        this(center, radius, innerRadius);
        this.selected = selected;
    }

    @Override
    public double area() {
        return super.area() - Math.PI * innerRadius * innerRadius;
    }

    @Override
    public void draw(Graphics g) {
        // Popuni spoljašnji krug (donut)
        g.setColor(fillColor);
        g.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);

        // Popuni unutrašnji krug bojom pozadine da "izbaci" rupu
        g.setColor(Color.WHITE); // ili neka boja pozadine panela
        g.fillOval(center.getX() - innerRadius, center.getY() - innerRadius, innerRadius * 2, innerRadius * 2);

        // Nacrtaj ivicu spoljašnjeg kruga
        g.setColor(edgeColor);
        g.drawOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);

        // Nacrtaj ivicu unutrašnjeg kruga (rupe)
        g.drawOval(center.getX() - innerRadius, center.getY() - innerRadius, innerRadius * 2, innerRadius * 2);

        // Ako je selektovan, nacrtaj okvir oko spoljnog kruga
        if (selected) {
            g.setColor(Color.BLUE);
            g.drawOval(center.getX() - radius - 2, center.getY() - radius - 2, radius * 2 + 4, radius * 2 + 4);
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", innerRadius = " + innerRadius;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Donut) {
            Donut temp = (Donut) o;
            return radius == temp.radius && innerRadius == temp.innerRadius && center.equals(temp.center);
        }
        return false;
    }

    @Override
    public boolean contains(int x, int y) {
        double dist = center.distance(new Point(x, y));
        return dist <= radius && dist >= innerRadius;
    }

    @Override
    public boolean contains(Point p) {
        return contains(p.getX(), p.getY());
    }

    public int getOuterRadius() {
        return radius;
    }

    public void setOuterRadius(int radius) {
        this.radius = radius;
    }

    public int getInnerRadius() {
        return innerRadius;
    }

    public void setInnerRadius(int innerRadius) {
        this.innerRadius = innerRadius;
    }
}
