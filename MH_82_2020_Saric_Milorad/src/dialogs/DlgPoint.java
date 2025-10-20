package dialogs;

import geometry.Point;
import java.awt.*;
import javax.swing.*;

public class DlgPoint extends JDialog {

    private JTextField txtX = new JTextField();
    private JTextField txtY = new JTextField();

    private JButton btnEdgeColor = new JButton("Point Color");

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Color pointColor = Color.BLACK;
    private boolean confirmed = false;

    public DlgPoint(Window parent, Point point) {
        super(parent, "Point Properties", ModalityType.APPLICATION_MODAL);
        setSize(300, 200);
        setLocationRelativeTo(parent);
        initGUI(point);
    }

    private void initGUI(Point point) {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("X:"));
        panel.add(txtX);
        panel.add(new JLabel("Y:"));
        panel.add(txtY);

        if (point != null) {
            txtX.setText(String.valueOf(point.getX()));
            txtY.setText(String.valueOf(point.getY()));
            pointColor = point.getEdgeColor();
        }

        btnEdgeColor.setBackground(pointColor);
        btnEdgeColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Choose Point Color", pointColor);
            if (chosen != null) {
                pointColor = chosen;
                btnEdgeColor.setBackground(pointColor);
            }
        });

        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        colorPanel.add(btnEdgeColor);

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
            int x = Integer.parseInt(txtX.getText());
            int y = Integer.parseInt(txtY.getText());

            if (x < 0 || y < 0) {
                JOptionPane.showMessageDialog(this, "Koordinate moraju biti veće ili jednake 0!", "Error", JOptionPane.ERROR_MESSAGE);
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

    public int getXValue() {
        return Integer.parseInt(txtX.getText());
    }

    public int getYValue() {
        return Integer.parseInt(txtY.getText());
    }

    public Color getChosenColor() {
        return pointColor;
    }

    public void setPoint(Point point) {
        if (point != null) {
            txtX.setText(String.valueOf(point.getX()));
            txtY.setText(String.valueOf(point.getY()));
            pointColor = point.getEdgeColor();
            btnEdgeColor.setBackground(pointColor);
        }
    }
}
