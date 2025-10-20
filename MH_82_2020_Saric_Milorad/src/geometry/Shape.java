package geometry;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Shape implements Moveable, Comparable<Shape> {

    protected boolean selected;

    // Dodate boje za ivicu i unutrašnjost oblika
    protected Color edgeColor = Color.BLACK;  // Boja ivice (outline)
    protected Color fillColor = Color.WHITE;  // Boja unutrašnjosti (fill)

    public Shape() {
        // podrazumevane boje su već postavljene gore
    }

    public Shape(boolean selected) {
        this.selected = selected;
    }

    // Metoda proverava da li tačka (x,y) pripada obliku
    public abstract boolean contains(int x, int y);

    // Metoda za crtanje oblika; koristi se boja ivice i punjenja
    public abstract void draw(Graphics g);

    // Selektovanost oblika
    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    // Getteri i setteri za boju ivice
    public Color getEdgeColor() {
        return edgeColor;
    }

    public void setEdgeColor(Color edgeColor) {
        this.edgeColor = edgeColor;
    }

    // Getteri i setteri za boju unutrašnjosti
    public Color getFillColor() {
        return fillColor;
    }

    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }
}
