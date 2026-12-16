package lab1;

import common.LabPanel;

import javax.swing.*;
import java.awt.GridLayout;

@SuppressWarnings("serial")
public final class MovementPanel extends LabPanel {
    private final JTextField startField = new JTextField("0");
    private final JTextField destinationField = new JTextField("15");
    private final JComboBox<String> strategies = new JComboBox<>(
            new String[]{"Пешком", "На лошади", "В полёте"});
    private final JButton stepButton = new JButton("Сделать шаг");
    private Hero hero;
    private int start;
    private int destination;

    public MovementPanel() {
        addRow("Начальная координата", startField);
        addRow("Координата цели", destinationField);
        addRow("Способ перемещения", strategies);

        JButton startButton = new JButton("Начать маршрут");
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        buttons.add(startButton);
        buttons.add(stepButton);
        addInput(buttons);

        startButton.addActionListener(event -> startRoute());
        stepButton.addActionListener(event -> move());
        stepButton.setEnabled(false);
    }

    private MovementStrategy selectedStrategy() {
        return switch (strategies.getSelectedIndex()) {
            case 1 -> new HorseRiding();
            case 2 -> new Flying();
            default -> new Walking();
        };
    }

    private void startRoute() {
        try {
            int newStart = Integer.parseInt(startField.getText().strip());
            int newDestination = Integer.parseInt(destinationField.getText().strip());
            start = newStart;
            destination = newDestination;
            hero = new Hero(start, selectedStrategy());
            showProgress();
            stepButton.setEnabled(start != destination);
        } catch (NumberFormatException exception) {
            showResult("Ошибка: введите целые координаты.");
        }
    }

    private void move() {
        hero.setMovementStrategy(selectedStrategy());
        hero.move(destination);
        showProgress();
        stepButton.setEnabled(hero.getPosition() != destination);
    }

    private void showProgress() {
        int position = hero.getPosition();
        long distance = Math.abs((long) destination - start);
        long remaining = Math.abs((long) destination - position);
        int filled = distance == 0 ? 20 : (int) ((distance - remaining) * 20 / distance);

        String result = """
                Маршрут: %d → %d
                Позиция героя: %d
                Осталось: %d
                Способ перемещения: %s (%d ед. за шаг)

                [%s%s]
                """.formatted(start, destination, position, remaining,
                hero.getMovementStrategy().name(), hero.getMovementStrategy().stepLength(),
                "#".repeat(filled), "-".repeat(20 - filled));
        if (position == destination) {
            result += "\nГерой достиг цели.";
        }
        showResult(result);
    }
}
