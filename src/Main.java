import lab1.MovementPanel;
import lab2.WarehousePanel;
import lab3.TranslatorPanel;
import lab4.StreamPanel;

import javax.swing.*;
import java.awt.*;

public final class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Курсовая работа по ООП");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] names = {
                "ЛР 1 — Стратегия перемещения",
                "ЛР 2 — Аннотации и Reflection API",
                "ЛР 3 — Переводчик",
                "ЛР 4 — Stream API"
        };

        JComboBox<String> labs = new JComboBox<>(names);
        CardLayout layout = new CardLayout();
        JPanel panels = new JPanel(layout);
        panels.add(new MovementPanel(), names[0]);
        panels.add(new WarehousePanel(), names[1]);
        panels.add(new TranslatorPanel(), names[2]);
        panels.add(new StreamPanel(), names[3]);

        labs.addActionListener(event -> layout.show(panels, (String) labs.getSelectedItem()));

        JPanel menu = new JPanel(new BorderLayout(8, 0));
        menu.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        menu.add(new JLabel("Лабораторная работа:"), BorderLayout.WEST);
        menu.add(labs, BorderLayout.CENTER);

        frame.add(menu, BorderLayout.NORTH);
        frame.add(panels, BorderLayout.CENTER);
        frame.setSize(840, 620);
        frame.setMinimumSize(new Dimension(680, 560));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
