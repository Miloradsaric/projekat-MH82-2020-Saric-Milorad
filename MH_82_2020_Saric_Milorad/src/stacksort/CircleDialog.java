package stacksort;

import geometry.Circle;
import geometry.Point;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CircleDialog extends JDialog {

    private JTextField tfX = new JTextField(5);
    private JTextField tfY = new JTextField(5);
    private JTextField tfRadius = new JTextField(5);

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Circle circle;
    private boolean editable;

    public CircleDialog(Frame owner, String title, boolean editable) {
        super(owner, title, true);
        this.editable = editable;
        initGUI();
        pack();
        setLocationRelativeTo(owner);
    }

    private void initGUI() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        panel.add(new JLabel("Center X:"));
        panel.add(tfX);
        panel.add(new JLabel("Center Y:"));
        panel.add(tfY);
        panel.add(new JLabel("Radius:"));
        panel.add(tfRadius);

        btnOK.addActionListener(e -> {
            if (validateInput()) {
                circle = new Circle(new Point(Integer.parseInt(tfX.getText()),
                                              Integer.parseInt(tfY.getText())),
                                    Integer.parseInt(tfRadius.getText()));
                dispose();
            }
        });

        btnCancel.addActionListener(e -> {
            circle = null;
            dispose();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnOK);
        buttonPanel.add(btnCancel);

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Postavi mogućnost uređivanja(za uklanjanje – nije moguće uređivati)
        tfX.setEditable(editable);
        tfY.setEditable(editable);
        tfRadius.setEditable(editable);
        btnOK.setEnabled(editable);
    }

    private boolean validateInput() {
        try {
            int x = Integer.parseInt(tfX.getText());
            int y = Integer.parseInt(tfY.getText());
            int radius = Integer.parseInt(tfRadius.getText());

            if (radius <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Radius must be greater than zero.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
            return true;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid integer values.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Circle getCircle() {
        return circle;
    }

    public void setCircle(Circle c) {
        if (c != null) {
            tfX.setText(String.valueOf(c.getCenter().getX()));
            tfY.setText(String.valueOf(c.getCenter().getY()));
            tfRadius.setText(String.valueOf(c.getRadius()));
        }
    }
}
