package dialogs;

import geometry.Rectangle;
import java.awt.*;
import javax.swing.*;

public class DlgRectangle extends JDialog {

    private JTextField txtX = new JTextField();
    private JTextField txtY = new JTextField();
    private JTextField txtWidth = new JTextField();
    private JTextField txtHeight = new JTextField();

    private JButton btnEdgeColor = new JButton("Edge Color");
    private JButton btnFillColor = new JButton("Fill Color");

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Color edgeColor = Color.BLACK;
    private Color fillColor = Color.WHITE;

    private boolean confirmed = false;

    public DlgRectangle(Window parent, Rectangle rect) {
        super(parent, "Rectangle Properties", ModalityType.APPLICATION_MODAL);
        setSize(300, 250);
        setLocationRelativeTo(parent);
        initGUI(rect);
    }

    private void initGUI(Rectangle rect) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("X coordinate:"));
        panel.add(txtX);
        panel.add(new JLabel("Y coordinate:"));
        panel.add(txtY);
        panel.add(new JLabel("Width:"));
        panel.add(txtWidth);
        panel.add(new JLabel("Height:"));
        panel.add(txtHeight);

        // Popuni postojeće vrednosti ako postoji Rectangle
        if (rect != null) {
            txtX.setText(String.valueOf(rect.getUpperLeft().getX()));
            txtY.setText(String.valueOf(rect.getUpperLeft().getY()));
            txtWidth.setText(String.valueOf(rect.getWidth()));
            txtHeight.setText(String.valueOf(rect.getHeight()));
            edgeColor = rect.getEdgeColor();
            fillColor = rect.getFillColor();
        }

        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnEdgeColor.setBackground(edgeColor);
        btnFillColor.setBackground(fillColor);
        colorPanel.add(btnEdgeColor);
        colorPanel.add(btnFillColor);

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
            int width = Integer.parseInt(txtWidth.getText());
            int height = Integer.parseInt(txtHeight.getText());

            if (x < 0 || y < 0 || width <= 0 || height <= 0) {
                JOptionPane.showMessageDialog(this, "Unesite pozitivne vrednosti!", "Error", JOptionPane.ERROR_MESSAGE);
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

    public int getWidthValue() {
        return Integer.parseInt(txtWidth.getText());
    }

    public int getHeightValue() {
        return Integer.parseInt(txtHeight.getText());
    }

    public Color getEdgeColor() {
        return edgeColor;
    }

    public Color getFillColor() {
        return fillColor;
    }
}
