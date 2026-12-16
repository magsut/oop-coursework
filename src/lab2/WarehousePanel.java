package lab2;

import common.LabPanel;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("serial")
public final class WarehousePanel extends LabPanel {
    private final JTextField destinationField = new JTextField("Магазин");
    private final JTextArea products = new JTextArea("Кружка | 0.25 | 24 | 6\nТарелка | 0.4 | 10 | 4", 5, 40);

    public WarehousePanel() {
        addRow("Получатель партии", destinationField);
        addInput(new JLabel("Товар | масса одной единицы (кг) | остаток | количество в партии"));
        addInput(new JScrollPane(products));
        JButton runButton = new JButton("Выполнить отгрузку");
        addInput(runButton);
        runButton.addActionListener(event -> runWarehouse());
    }

    private void runWarehouse() {
        try {
            Warehouse warehouse = new Warehouse();
            Map<Warehouse.Product, Integer> quantities = new HashMap<>();

            for (String line : products.getText().split("\\R")) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length != 4) {
                    throw new IllegalArgumentException("Для каждого товара нужно указать четыре значения.");
                }

                Warehouse.Product product = new Warehouse.Product(
                        parts[0].strip(), Double.parseDouble(parts[1].strip().replace(',', '.')));
                int stock = Integer.parseInt(parts[2].strip());
                int quantity = Integer.parseInt(parts[3].strip());

                if (stock < 0) {
                    throw new IllegalArgumentException("Остаток не может быть отрицательным.");
                }
                if (quantities.containsKey(product)) {
                    throw new IllegalArgumentException("Товар указан повторно: " + product.name());
                }
                if (stock > 0) {
                    warehouse.addStock(product, stock);
                }
                quantities.put(product, quantity);
            }

            Warehouse.Shipment shipment = new Warehouse.Shipment(quantities);
            showResult(WarehouseDemo.run(warehouse, shipment, destinationField.getText()));
        } catch (ReflectiveOperationException | IllegalArgumentException | IllegalStateException exception) {
            showError(exception);
        }
    }
}
