package drawing;

import geometry.Shape;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {

    private PnlDrawing pnlDrawing = new PnlDrawing();

    private JButton btnPoint = new JButton("Point");
    private JButton btnLine = new JButton("Line");
    private JButton btnRectangle = new JButton("Rectangle");
    private JButton btnCircle = new JButton("Circle");
    private JButton btnDonut = new JButton("Donut");
    private JButton btnEdit = new JButton("Edit");
    private JButton btnDelete = new JButton("Delete");

    public MainFrame() {
        setTitle("Drawing App - Saric Milorad MH82/2020");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        initGUI();
    }

    private void initGUI() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(btnPoint);
        buttonPanel.add(btnLine);
        buttonPanel.add(btnRectangle);
        buttonPanel.add(btnCircle);
        buttonPanel.add(btnDonut);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);

        add(buttonPanel, BorderLayout.NORTH);
        add(pnlDrawing, BorderLayout.CENTER);

        // Dodaj akcije za alatke
        btnPoint.addActionListener(e -> pnlDrawing.setCurrentTool(PnlDrawing.Tool.POINT));
        btnLine.addActionListener(e -> pnlDrawing.setCurrentTool(PnlDrawing.Tool.LINE));
        btnRectangle.addActionListener(e -> pnlDrawing.setCurrentTool(PnlDrawing.Tool.RECTANGLE));
        btnCircle.addActionListener(e -> pnlDrawing.setCurrentTool(PnlDrawing.Tool.CIRCLE));
        btnDonut.addActionListener(e -> pnlDrawing.setCurrentTool(PnlDrawing.Tool.DONUT));

        // Dugme Edit
        btnEdit.addActionListener(e -> {
            Shape selected = pnlDrawing.getSelectedShape();
            if (selected != null) {
                pnlDrawing.editSelectedShape(this);
            } else {
                JOptionPane.showMessageDialog(this, "Nijedan oblik nije selektovan!");
            }
        });

        //Dugme Delete
        btnDelete.addActionListener(e -> {
            Shape selected = pnlDrawing.getSelectedShape();
            if (selected != null) {
                int response = JOptionPane.showConfirmDialog(
                        this,
                        "Da li ste sigurni da želite da obrišete selektovani oblik?",
                        "Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION
                );
                if (response == JOptionPane.YES_OPTION) {
                    pnlDrawing.removeShape(selected);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Nijedan oblik nije selektovan!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
