package stacksort;

import geometry.Circle;
import geometry.Point;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

public class StackApp extends JFrame {

    private Stack<Circle> circleStack = new Stack<>();
    private DefaultListModel<Circle> listModel = new DefaultListModel<>();
    private JList<Circle> circleJList = new JList<>(listModel);

    private JButton btnAdd = new JButton("Add Circle");
    private JButton btnRemove = new JButton("Remove Circle");

    public StackApp() {
        setTitle("StackApp - Saric Milorad MH82/2020");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Centriraj prozor
        initGUI();
    }

    private void initGUI() {
        JPanel panel = new JPanel(new BorderLayout(10,10));

        circleJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(circleJList);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        // Dodavanje kruga na stek i u listu
        btnAdd.addActionListener(e -> {
            CircleDialog dialog = new CircleDialog(this, "Add Circle", true);
            dialog.setVisible(true);
            Circle newCircle = dialog.getCircle();
            if (newCircle != null) {
                circleStack.push(newCircle);
                listModel.add(0, newCircle); // Dodaj na početak da bude LIFO
            }
        });

        // Uklanjanje kruga sa steka i prikaza sa potvrdom
        btnRemove.addActionListener(e -> {
            if (circleStack.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Stack is empty!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Circle topCircle = circleStack.peek();
            CircleDialog dialog = new CircleDialog(this, "Remove Circle", false);
            dialog.setCircle(topCircle);
            dialog.setVisible(true);

            if (!dialog.isVisible()) {
                // Potvrda za brisanje
                int response = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to remove this circle?",
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (response == JOptionPane.YES_OPTION) {
                    circleStack.pop();
                    listModel.remove(0);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StackApp().setVisible(true);
        });
    }
}