package stacksort;

import geometry.Circle;
import geometry.Point;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

public class SortApp extends JFrame {

    private Stack<Circle> circleStack = new Stack<>();
    private DefaultListModel<Circle> listModel = new DefaultListModel<>();
    private JList<Circle> circleJList = new JList<>(listModel);
    private JButton btnSort = new JButton("Sort Circles");
    private JButton btnReset = new JButton("Reset List"); // novo dugme

    public SortApp() {
        setTitle("SortApp - Saric Milorad MH82/2020");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        initData();
        initGUI();
    }

    private void initData() {
        circleStack.push(new Circle(new Point(10, 10), 5));
        circleStack.push(new Circle(new Point(20, 20), 3));
        circleStack.push(new Circle(new Point(30, 30), 8));
        circleStack.push(new Circle(new Point(40, 40), 2));

        for (Circle c : circleStack) {
            listModel.addElement(c);
        }
    }

    private void initGUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        circleJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(circleJList);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSort);
        buttonPanel.add(btnReset); // dodaj novo dugme

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        btnSort.addActionListener(e -> {
            java.util.List<Circle> circles = new java.util.ArrayList<>();
            for (int i = 0; i < listModel.size(); i++) {
                circles.add(listModel.get(i));
            }

            circles.sort((c1, c2) -> Double.compare(c2.area(), c1.area()));

            listModel.clear();
            for (Circle c : circles) {
                listModel.addElement(c);
            }
        });

        btnReset.addActionListener(e -> {
            listModel.clear();
            for (Circle c : circleStack) {
                listModel.addElement(c);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SortApp().setVisible(true);
        });
    }
}
