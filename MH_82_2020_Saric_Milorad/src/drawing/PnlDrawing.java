package drawing;

import dialogs.*;

import geometry.Shape;
import geometry.Point;
import geometry.Line;
import geometry.Rectangle;
import geometry.Circle;
import geometry.Donut;
import java.awt.Window;
import javax.swing.*;
import java.awt.Color;
import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class PnlDrawing extends JPanel {

    public enum Tool { POINT, LINE, RECTANGLE, CIRCLE, DONUT }
    private Tool currentTool = Tool.POINT;

    private List<Shape> shapes = new ArrayList<>();
    private Shape selectedShape = null;

    private Point lineStartPoint = null;

    public PnlDrawing() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();

                // prvo proveri da li je kliknut neki postojeći oblik
                Shape clickedShape = null;
                for (int i = shapes.size() - 1; i >= 0; i--) {
                    if (shapes.get(i).contains(x, y)) {
                        clickedShape = shapes.get(i);
                        break;
                    }
                }

                if (clickedShape != null) {
                    setSelectedShape(clickedShape);
                    return; // Izlazimo iz metode, ne crtamo ništa
                } else {
                    clearSelection(); // kliknuto na prazno, moguće crtanje
                }

                // sada otvorimo dijalog za crtanje samo ako nije kliknut oblik
                switch (currentTool) {
                    case POINT -> {
                        Point tempPoint = new Point(x, y);
                        DlgPoint dlgPoint = new DlgPoint(SwingUtilities.getWindowAncestor(PnlDrawing.this), tempPoint);
                        dlgPoint.setVisible(true);
                        if (dlgPoint.isConfirmed()) {
                            Point p = new Point(dlgPoint.getXValue(), dlgPoint.getYValue());
                            p.setEdgeColor(dlgPoint.getChosenColor());
                            addShape(p);
                            clearSelection();
                        }
                    }

                    case LINE -> {
                        if (lineStartPoint == null) {
                            lineStartPoint = new Point(x, y);
                        } else {
                            Line tempLine = new Line(lineStartPoint, new Point(x, y));
                            DlgLine dlgLine = new DlgLine(SwingUtilities.getWindowAncestor(PnlDrawing.this), tempLine);
                            dlgLine.setVisible(true);
                            if (dlgLine.isConfirmed()) {
                                Line line = new Line(
                                        new Point(dlgLine.getStartX(), dlgLine.getStartY()),
                                        new Point(dlgLine.getEndX(), dlgLine.getEndY())
                                );
                                line.setEdgeColor(dlgLine.getChosenColor());
                                addShape(line);
                                clearSelection();
                            }
                            lineStartPoint = null;
                        }
                    }

                    case RECTANGLE -> {
                        Rectangle tempRect = new Rectangle(new Point(x, y), 1, 1);
                        DlgRectangle dlgRect = new DlgRectangle(SwingUtilities.getWindowAncestor(PnlDrawing.this), tempRect);
                        dlgRect.setVisible(true);
                        if (dlgRect.isConfirmed()) {
                            Rectangle rect = new Rectangle(
                                    new Point(dlgRect.getXValue(), dlgRect.getYValue()),
                                    dlgRect.getWidthValue(),
                                    dlgRect.getHeightValue()
                            );
                            rect.setEdgeColor(dlgRect.getEdgeColor());
                            rect.setFillColor(dlgRect.getFillColor());
                            addShape(rect);
                            clearSelection();
                        }
                    }

                    case CIRCLE -> {
                        Circle tempCircle = new Circle(new Point(x, y), 1);
                        DlgCircle dlgCircle = new DlgCircle(SwingUtilities.getWindowAncestor(PnlDrawing.this), tempCircle);
                        dlgCircle.setVisible(true);
                        if (dlgCircle.isConfirmed()) {
                            int radius = dlgCircle.getRadius();
                            if (radius <= 0) {
                                JOptionPane.showMessageDialog(PnlDrawing.this, "Poluprečnik mora biti veći od nule!", "Greška", JOptionPane.ERROR_MESSAGE);
                                break;
                            }
                            Circle circle = new Circle(
                                    new Point(dlgCircle.getCenterX(), dlgCircle.getCenterY()),
                                    radius
                            );
                            circle.setEdgeColor(dlgCircle.getEdgeColor());
                            circle.setFillColor(dlgCircle.getFillColor());
                            addShape(circle);
                            clearSelection();
                        }
                    }

                    case DONUT -> {
                        Donut tempDonut = new Donut(new Point(x, y), 10, 5);
                        DlgDonut dlgDonut = new DlgDonut(SwingUtilities.getWindowAncestor(PnlDrawing.this), tempDonut);
                        dlgDonut.setVisible(true);
                        if (dlgDonut.isConfirmed()) {
                            int outerRadius = dlgDonut.getOuterRadius();
                            int innerRadius = dlgDonut.getInnerRadius();
                            if (outerRadius <= 0 || innerRadius <= 0 || innerRadius >= outerRadius) {
                                JOptionPane.showMessageDialog(PnlDrawing.this, "Neispravne vrednosti za poluprečnike!", "Greška", JOptionPane.ERROR_MESSAGE);
                                break;
                            }
                            Donut donut = new Donut(
                                    new Point(dlgDonut.getCenterX(), dlgDonut.getCenterY()),
                                    outerRadius,
                                    innerRadius
                            );
                            donut.setEdgeColor(dlgDonut.getEdgeColor());
                            donut.setFillColor(dlgDonut.getFillColor());
                            addShape(donut);
                            clearSelection();
                        }
                    }
                }
            }
        });
    }

    // Metoda za modifikaciju selektovanog oblika
    public void editSelectedShape(Window parent) {
        if (selectedShape == null) {
            JOptionPane.showMessageDialog(this, "Nijedan oblik nije selektovan!");
            return;
        }

        if (selectedShape instanceof Point p) {
            DlgPoint dlg = new DlgPoint(parent, p);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                p.setX(dlg.getXValue());
                p.setY(dlg.getYValue());
                p.setEdgeColor(dlg.getChosenColor());
                repaint();
            }

        } else if (selectedShape instanceof Line l) {
            DlgLine dlg = new DlgLine(parent, l);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                l.setStartPoint(new Point(dlg.getStartX(), dlg.getStartY()));
                l.setEndPoint(new Point(dlg.getEndX(), dlg.getEndY()));
                l.setEdgeColor(dlg.getChosenColor());
                repaint();
            }

        } else if (selectedShape instanceof Rectangle r) {
            DlgRectangle dlg = new DlgRectangle(parent, r);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                r.setUpperLeft(new Point(dlg.getXValue(), dlg.getYValue()));
                r.setWidth(dlg.getWidthValue());
                r.setHeight(dlg.getHeightValue());
                r.setEdgeColor(dlg.getEdgeColor());
                r.setFillColor(dlg.getFillColor());
                repaint();
            }

        } else if (selectedShape instanceof Circle c) {
            DlgCircle dlg = new DlgCircle(parent, c);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                try {
                    int radius = dlg.getRadius();
                    if (radius <= 0) {
                        JOptionPane.showMessageDialog(this, "Poluprečnik mora biti veći od nule!", "Greška", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    c.setCenter(new Point(dlg.getCenterX(), dlg.getCenterY()));
                    c.setRadius(radius);
                    c.setEdgeColor(dlg.getEdgeColor());
                    c.setFillColor(dlg.getFillColor());
                    repaint();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Greška: " + ex.getMessage(),
                            "Neispravan poluprečnik",
                            JOptionPane.ERROR_MESSAGE);
                }
            }

        } else if (selectedShape instanceof Donut d) {
            DlgDonut dlg = new DlgDonut(parent, d);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                int outerRadius = dlg.getOuterRadius();
                int innerRadius = dlg.getInnerRadius();
                if (outerRadius <= 0 || innerRadius <= 0 || innerRadius >= outerRadius) {
                    JOptionPane.showMessageDialog(this, "Neispravne vrednosti za poluprečnike!", "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                d.setCenter(new Point(dlg.getCenterX(), dlg.getCenterY()));
                d.setOuterRadius(outerRadius);
                d.setInnerRadius(innerRadius);
                d.setEdgeColor(dlg.getEdgeColor());
                d.setFillColor(dlg.getFillColor());
                repaint();
            }
        }
    }

    // Ostale metode
    public void setCurrentTool(Tool tool) {
        currentTool = tool;
        lineStartPoint = null;
        clearSelection();
    }

    public Tool getCurrentTool() {
        return currentTool;
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
        repaint();
    }

    public void removeShape(Shape shape) {
        shapes.remove(shape);
        repaint();
    }

    public void clearSelection() {
        if (selectedShape != null) {
            selectedShape.setSelected(false);
            selectedShape = null;
            repaint();
        }
    }

    public Shape getSelectedShape() {
        return selectedShape;
    }

    public void setSelectedShape(Shape shape) {
        if (selectedShape != null) selectedShape.setSelected(false);
        selectedShape = shape;
        if (shape != null) shape.setSelected(true);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) shape.draw(g);

        // Crveno označavanje selektovanog oblika
        for (Shape shape : shapes) {
            if (shape.isSelected()) {
                Graphics2D g2 = (Graphics2D) g;
                Stroke oldStroke = g2.getStroke();
                g2.setStroke(new BasicStroke(2));
                g2.setColor(Color.RED);

                if (shape instanceof Point p)
                    g2.drawRect(p.getX() - 3, p.getY() - 3, 6, 6);
                else if (shape instanceof Line l)
                    g2.drawLine(l.getStartPoint().getX(), l.getStartPoint().getY(),
                            l.getEndPoint().getX(), l.getEndPoint().getY());
                else if (shape instanceof Rectangle r)
                    g2.drawRect(r.getUpperLeft().getX() - 3, r.getUpperLeft().getY() - 3,
                            r.getWidth() + 6, r.getHeight() + 6);
                else if (shape instanceof Circle c)
                    g2.drawOval(c.getCenter().getX() - c.getRadius() - 3,
                            c.getCenter().getY() - c.getRadius() - 3,
                            2 * c.getRadius() + 6, 2 * c.getRadius() + 6);
                else if (shape instanceof Donut d)
                    g2.drawOval(d.getCenter().getX() - d.getOuterRadius() - 3,
                            d.getCenter().getY() - d.getOuterRadius() - 3,
                            2 * d.getOuterRadius() + 6, 2 * d.getOuterRadius() + 6);

                g2.setStroke(oldStroke);
                g2.setColor(Color.BLACK);
            }
        }
    }
}
