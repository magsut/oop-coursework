package common;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings({"serial", "this-escape"})
public abstract class LabPanel extends JPanel {
    protected final JPanel input = new JPanel();
    protected final JTextArea output = new JTextArea();

    public LabPanel() {
        super(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
        add(input, BorderLayout.NORTH);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createTitledBorder("Результат"));
        add(scroll, BorderLayout.CENTER);
    }

    protected void addRow(String label, JComponent component) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        JLabel title = new JLabel(label);
        title.setPreferredSize(new Dimension(165, title.getPreferredSize().height));
        row.add(title, BorderLayout.WEST);
        row.add(component, BorderLayout.CENTER);
        addInput(row);
    }

    protected void addInput(JComponent component) {
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.add(component);
        input.add(Box.createVerticalStrut(8));
    }

    protected void showResult(String result) {
        output.setText(result);
        output.setCaretPosition(0);
    }

    protected void showError(Exception exception) {
        showResult("Ошибка: " + exception.getMessage());
    }
}
