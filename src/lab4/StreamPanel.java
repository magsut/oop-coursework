package lab4;

import common.LabPanel;

import javax.swing.*;
import java.awt.GridLayout;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

@SuppressWarnings("serial")
public final class StreamPanel extends LabPanel {
    private final JComboBox<String> methods = new JComboBox<>(new String[]{
            "Среднее значение списка целых чисел",
            "Строки в верхнем регистре с префиксом",
            "Квадраты неповторяющихся чисел",
            "Последний элемент коллекции",
            "Сумма чётных чисел",
            "Map: первый символ → остальная часть строки"
    });
    private final JTextArea values = new JTextArea("1 2 4", 6, 40);
    private final JLabel hint = new JLabel();
    private final String[] examples = {
            "1 2 4", "cat\nDog", "2 3 2 4", "a\nb\nc", "1 2 4 7", "apple\nbanana"
    };

    public StreamPanel() {
        addRow("Метод", methods);
        addInput(hint);
        addInput(new JScrollPane(values));

        JButton exampleButton = new JButton("Подставить пример");
        JButton runButton = new JButton("Выполнить");
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        buttons.add(exampleButton);
        buttons.add(runButton);
        addInput(buttons);

        methods.addActionListener(event -> updateHint());
        exampleButton.addActionListener(event -> values.setText(examples[methods.getSelectedIndex()]));
        runButton.addActionListener(event -> runMethod());
        updateHint();
    }

    private void updateHint() {
        int index = methods.getSelectedIndex();
        if (index == 0 || index == 2 || index == 4) {
            hint.setText("Целые числа через пробел (пустое поле — пустой список или массив).");
        } else {
            hint.setText("Каждая строка — отдельный элемент коллекции (пустое поле — пустой список).");
        }
    }

    private List<Integer> readNumbers() {
        String text = values.getText().strip();
        if (text.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(text.split("\\s+"))
                .map(Integer::parseInt)
                .toList();
    }

    private List<String> readStrings() {
        String text = values.getText();
        return text.isEmpty() ? List.of() : Arrays.asList(text.split("\\R", -1));
    }

    private void runMethod() {
        try {
            String result = switch (methods.getSelectedIndex()) {
                case 0 -> {
                    OptionalDouble average = StreamTasks.average(readNumbers());
                    yield average.isPresent() ? String.valueOf(average.getAsDouble()) : "Список пуст.";
                }
                case 1 -> StreamTasks.uppercaseWithPrefix(readStrings()).toString();
                case 2 -> StreamTasks.uniqueSquares(readNumbers()).toString();
                case 3 -> String.valueOf(StreamTasks.lastElement(readStrings()));
                case 4 -> String.valueOf(StreamTasks.sumEvenNumbers(
                        readNumbers().stream().mapToInt(Integer::intValue).toArray()));
                case 5 -> StreamTasks.mapByFirstCharacter(readStrings()).toString();
                default -> throw new IllegalStateException("Неизвестный метод.");
            };
            showResult(result);
        } catch (RuntimeException exception) {
            showError(exception);
        }
    }
}
