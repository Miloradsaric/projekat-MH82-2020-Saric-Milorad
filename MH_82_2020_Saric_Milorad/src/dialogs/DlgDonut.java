package dialogs;

import geometry.Donut;
import java.awt.*;
import javax.swing.*;

public class DlgDonut extends JDialog {

    private JTextField txtCenterX = new JTextField();
    private JTextField txtCenterY = new JTextField();
    private JTextField txtOuterRadius = new JTextField();
    private JTextField txtInnerRadius = new JTextField();

    private JButton btnEdgeColor = new JButton("Edge Color");
    private JButton btnFillColor = new JButton("Fill Color");

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    private boolean confirmed = false;

    public DlgDonut(Window parent, Donut donut) {
        super(parent, "Donut Properties", ModalityType.APPLICATION_MODAL);
        setSize(350, 250);
        setLocationRelativeTo(parent);
        initGUI(donut);
    }

    private void initGUI(Donut donut) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Center X:"));
        panel.add(txtCenterX);
        panel.add(new JLabel("Center Y:"));
        panel.add(txtCenterY);
        panel.add(new JLabel("Outer Radius:"));
        panel.add(txtOuterRadius);
        panel.add(new JLabel("Inner Radius:"));
        panel.add(txtInnerRadius);

        if (donut != null) {
            txtCenterX.setText(String.valueOf(donut.getCenter().getX()));
            txtCenterY.setText(String.valueOf(donut.getCenter().getY()));
            txtOuterRadius.setText(String.valueOf(donut.getOuterRadius()));
            txtInnerRadius.setText(String.valueOf(donut.getInnerRadius()));
            edgeColor = donut.getEdgeColor();
            fillColor = donut.getFillColor();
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
            int outer = Integer.parseInt(txtOuterRadius.getText());
            int inner = Integer.parseInt(txtInnerRadius.getText());

            if (x < 0 || y < 0 || outer <= 0 || inner < 0 || inner >= outer) {
                JOptionPane.showMessageDialog(this,
                        "Unesite pozitivne koordinate i poluprečnike.\nUnutrašnji radius mora biti manji od spoljašnjeg.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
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

    public int getOuterRadius() {
        return Integer.parseInt(txtOuterRadius.getText());
    }

    public int getInnerRadius() {
        return Integer.parseInt(txtInnerRadius.getText());
    }

    public Color getEdgeColor() {
        return edgeColor;
    }

    public Color getFillColor() {
        return fillColor;
    }

    public void setDonut(Donut donut) {
        if (donut != null) {
            txtCenterX.setText(String.valueOf(donut.getCenter().getX()));
            txtCenterY.setText(String.valueOf(donut.getCenter().getY()));
            txtOuterRadius.setText(String.valueOf(donut.getOuterRadius()));
            txtInnerRadius.setText(String.valueOf(donut.getInnerRadius()));
            edgeColor = donut.getEdgeColor();
            fillColor = donut.getFillColor();
            btnEdgeColor.setBackground(edgeColor);
            btnFillColor.setBackground(fillColor);
        }
    }
}
