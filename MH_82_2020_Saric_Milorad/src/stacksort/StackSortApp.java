package stacksort;

import geometry.Circle;
import geometry.Point;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.Stack;

public class StackSortApp extends JFrame {

    private Stack<Circle> circleStack = new Stack<>();
    private DefaultListModel<Circle> listModel = new DefaultListModel<>();
    private JList<Circle> circleJList = new JList<>(listModel);

    private JButton btnAdd = new JButton("Add Circle");
    private JButton btnRemove = new JButton("Remove Circle");
    private JButton btnSort = new JButton("Sort Circles");

    public StackSortApp() {
        setTitle("Stack & Sort App - Saric Milorad MH82/2020");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);
        initGUI();
    }

    private void initGUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        // JList prikaz
        circleJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(circleJList);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Panel sa dugmićima
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnSort);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Dodavanje kruga
        btnAdd.addActionListener(e -> {
            CircleDialog dialog = new CircleDialog(this, "Add Circle", true);
            dialog.setVisible(true);
            Circle newCircle = dialog.getCircle();
            if (newCircle != null) {
                circleStack.push(newCircle);
                listModel.add(0, newCircle); // LIFO prikaz
            }
        });

        // Uklanjanje kruga
        btnRemove.addActionListener(e -> {
            if (circleStack.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Stack is empty!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Circle topCircle = circleStack.peek();
            CircleDialog dialog = new CircleDialog(this, "Remove Circle", false);
            dialog.setCircle(topCircle);
            dialog.setVisible(true);

            // Pitam korisnika da li je siguran
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this circle?", "Confirm Remove", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                circleStack.pop();
                listModel.remove(0);
            }
        });

        // Sortiranje krugova po površini (opadajuće)
        btnSort.addActionListener(e -> {
            java.util.List<Circle> circles = new java.util.ArrayList<>();
            for (int i = 0; i < listModel.size(); i++) {
                circles.add(listModel.get(i));
            }

            circles.sort((c1, c2) -> Double.compare(c2.area(), c1.area())); // opadajuće

            listModel.clear();
            for (Circle c : circles) {
                listModel.addElement(c);
            }

            // Ažuriram i stek ako želim da bude u istom poretku
            circleStack.clear();
            circleStack.addAll(circles);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StackSortApp().setVisible(true);
        });
    }
}
