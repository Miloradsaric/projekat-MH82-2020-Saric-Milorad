package dialogs;

import geometry.Line;
import java.awt.*;
import javax.swing.*;

public class DlgLine extends JDialog {

    private JTextField txtStartX = new JTextField();
    private JTextField txtStartY = new JTextField();
    private JTextField txtEndX = new JTextField();
    private JTextField txtEndY = new JTextField();

    private JButton btnColor = new JButton("Line Color");

    private JButton btnOK = new JButton("OK");
    private JButton btnCancel = new JButton("Cancel");

    private Color lineColor = Color.BLACK;
    private boolean confirmed = false;

    public DlgLine(Window parent, Line line) {
        super(parent, "Line Properties", ModalityType.APPLICATION_MODAL);
        setSize(300, 250);
        setLocationRelativeTo(parent);
        initGUI(line);
    }

    private void initGUI(Line line) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Start X:"));
        panel.add(txtStartX);
        panel.add(new JLabel("Start Y:"));
        panel.add(txtStartY);
        panel.add(new JLabel("End X:"));
        panel.add(txtEndX);
        panel.add(new JLabel("End Y:"));
        panel.add(txtEndY);

        if (line != null) {
            txtStartX.setText(String.valueOf(line.getStartPoint().getX()));
            txtStartY.setText(String.valueOf(line.getStartPoint().getY()));
            txtEndX.setText(String.valueOf(line.getEndPoint().getX()));
            txtEndY.setText(String.valueOf(line.getEndPoint().getY()));
            lineColor = line.getEdgeColor();
        }

        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnColor.setBackground(lineColor);
        colorPanel.add(btnColor);

        btnColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Choose Line Color", lineColor);
            if (chosen != null) {
                lineColor = chosen;
                btnColor.setBackground(lineColor);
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
            int startX = Integer.parseInt(txtStartX.getText());
            int startY = Integer.parseInt(txtStartY.getText());
            int endX = Integer.parseInt(txtEndX.getText());
            int endY = Integer.parseInt(txtEndY.getText());

            if (startX < 0 || startY < 0 || endX < 0 || endY < 0) {
                JOptionPane.showMessageDialog(this, "Unesite pozitivne koordinate!", "Error", JOptionPane.ERROR_MESSAGE);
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

    public int getStartX() {
        return Integer.parseInt(txtStartX.getText());
    }

    public int getStartY() {
        return Integer.parseInt(txtStartY.getText());
    }

    public int getEndX() {
        return Integer.parseInt(txtEndX.getText());
    }

    public int getEndY() {
        return Integer.parseInt(txtEndY.getText());
    }

    public Color getChosenColor() {
        return lineColor;
    }

    public void setLine(Line line) {
        if (line != null) {
            txtStartX.setText(String.valueOf(line.getStartPoint().getX()));
            txtStartY.setText(String.valueOf(line.getStartPoint().getY()));
            txtEndX.setText(String.valueOf(line.getEndPoint().getX()));
            txtEndY.setText(String.valueOf(line.getEndPoint().getY()));
            lineColor = line.getEdgeColor();
            btnColor.setBackground(lineColor);
        }
    }
}
