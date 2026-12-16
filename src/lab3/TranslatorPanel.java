package lab3;

import common.LabPanel;

import javax.swing.*;
import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@SuppressWarnings("serial")
public final class TranslatorPanel extends LabPanel {
    private final JTextField dictionaryField = new JTextField("dictionary.txt");
    private final JTextArea sourceText = new JTextArea("Good morning! I look forward to the meeting.", 6, 40);

    public TranslatorPanel() {
        JButton dictionaryButton = new JButton("Выбрать...");
        JPanel dictionaryRow = new JPanel(new BorderLayout(8, 0));
        dictionaryRow.add(dictionaryField, BorderLayout.CENTER);
        dictionaryRow.add(dictionaryButton, BorderLayout.EAST);
        addRow("Файл словаря", dictionaryRow);

        JButton textButton = new JButton("Открыть файл текста...");
        addInput(textButton);

        sourceText.setLineWrap(true);
        sourceText.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(sourceText);
        scroll.setBorder(BorderFactory.createTitledBorder("Текст для перевода"));
        addInput(scroll);

        JButton translateButton = new JButton("Перевести");
        addInput(translateButton);

        dictionaryButton.addActionListener(event -> chooseDictionary());
        textButton.addActionListener(event -> chooseTextFile());
        translateButton.addActionListener(event -> translate());
    }

    private void chooseDictionary() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            dictionaryField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void chooseTextFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                loadText(chooser.getSelectedFile().toPath());
            } catch (IOException exception) {
                showError(exception);
            }
        }
    }

    private void loadText(Path path) throws IOException {
        String text = Files.readString(path, StandardCharsets.UTF_8);
        if (text.startsWith("\uFEFF")) {
            text = text.substring(1);
        }
        sourceText.setText(text);
        sourceText.setCaretPosition(0);
    }

    private void translate() {
        try {
            Translator translator = Translator.fromFile(dictionaryField.getText().strip());
            showResult(translator.translate(sourceText.getText()));
        } catch (FileReadException | InvalidFileFormatException exception) {
            showError(exception);
        }
    }
}
