package dialogs;

import geometry.Circle;
import java.awt.*;
import javax.swing.*;

public class DlgCircle extends JDialog {

    private JTextField txtCenterX = new JTextField();
    private JTextField txtCenterY = new JTextField();
    private JTextField txtRadius = new JTextField();

    private JButton btnEdgeColor = new JButton("Edge Color");
    private JButton btnFillColor = new JButton("Fill Color");

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    private boolean confirmed = false;

    public DlgCircle(Window parent, Circle circle) {
        super(parent, "Circle Properties", ModalityType.APPLICATION_MODAL);
        setSize(300, 250);
        setLocationRelativeTo(parent);
        initGUI(circle);
    }

    private void initGUI(Circle circle) {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Center X:"));
        panel.add(txtCenterX);
        panel.add(new JLabel("Center Y:"));
        panel.add(txtCenterY);
        panel.add(new JLabel("Radius:"));
        panel.add(txtRadius);

        if (circle != null) {
            txtCenterX.setText(String.valueOf(circle.getCenter().getX()));
            txtCenterY.setText(String.valueOf(circle.getCenter().getY()));
            txtRadius.setText(String.valueOf(circle.getRadius()));
            edgeColor = circle.getEdgeColor();
            fillColor = circle.getFillColor();
        }

        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnEdgeColor.setBackground(edgeColor);
        btnFillColor.setBackground(fillColor);

        btnEdgeColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Choose Edge Color", edgeColor);
            if (chosen != null) {
                edgeColor = chosen;
                btnEdgeColor.setBackground(edgeColor);
            }
        });

        btnFillColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Choose Fill Color", fillColor);
            if (chosen != null) {
                fillColor = chosen;
                btnFillColor.setBackground(fillColor);
            }
        });

        colorPanel.add(btnEdgeColor);
        colorPanel.add(btnFillColor);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonsPanel.add(btnOK);
        buttonsPanel.add(btnCancel);

        btnOK.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                setVisible(false);
            }
        });

        btnCancel.addActionListener(e -> setVisible(false));

        add(panel, BorderLayout.CENTER);
        add(colorPanel, BorderLayout.NORTH);
        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private boolean validateInput() {
        try {
            int x = Integer.parseInt(txtCenterX.getText());
            int y = Integer.parseInt(txtCenterY.getText());
            int r = Integer.parseInt(txtRadius.getText());

            if (x < 0 || y < 0 || r <= 0) {
                JOptionPane.showMessageDialog(this, "Unesite pozitivne koordinate i poluprečnik!", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Unesite validne brojeve!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public int getCenterX() {
        return Integer.parseInt(txtCenterX.getText());
    }

    public int getCenterY() {
        return Integer.parseInt(txtCenterY.getText());
    }

    public int getRadius() {
        return Integer.parseInt(txtRadius.getText());
    }

    public Color getEdgeColor() {
        return edgeColor;
    }

    public Color getFillColor() {
        return fillColor;
    }

    public void setCircle(Circle circle) {
        if (circle != null) {
            txtCenterX.setText(String.valueOf(circle.getCenter().getX()));
            txtCenterY.setText(String.valueOf(circle.getCenter().getY()));
            txtRadius.setText(String.valueOf(circle.getRadius()));
            edgeColor = circle.getEdgeColor();
            fillColor = circle.getFillColor();
            btnEdgeColor.setBackground(edgeColor);
            btnFillColor.setBackground(fillColor);
        }
    }
}
