package calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

public class CalculatorController {
    @FXML private TextField display;

    private double currentValue = 0;
    private String currentOperator = "";
    private boolean isNewNumber = true;

    @FXML
    public void initialize() {
        display.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("^[0-9+\\-*/.()]*$")) display.setText(oldVal);
        });
        display.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) onEqual();
        });
    }

    @FXML private void onDigit(javafx.event.ActionEvent event) {
        if (isNewNumber) {
            display.clear();
            isNewNumber = false;
        }
        display.appendText(((javafx.scene.control.Button) event.getSource()).getText());
    }

    @FXML private void onOperator(javafx.event.ActionEvent event) {
        calculate();
        currentOperator = ((javafx.scene.control.Button) event.getSource()).getText();
        isNewNumber = true;
    }

    @FXML private void onEqual() {
        calculate();
        currentOperator = "";
        isNewNumber = true;
    }

    @FXML private void onClear() {
        display.clear();
        currentValue = 0;
        currentOperator = "";
        isNewNumber = true;
    }

    private void calculate() {
        if (display.getText().isEmpty()) return;
        double newValue = Double.parseDouble(display.getText());

        if (currentOperator.equals("+")) currentValue += newValue;
        else if (currentOperator.equals("-")) currentValue -= newValue;
        else if (currentOperator.equals("*")) currentValue *= newValue;
        else if (currentOperator.equals("/")) {
            if (newValue == 0) {
                new Alert(Alert.AlertType.ERROR, "Ошибка: Деление на ноль!").showAndWait();
                onClear();
                return;
            }
            currentValue /= newValue;
        } else {
            currentValue = newValue;
        }

        display.setText(currentValue % 1 == 0 ? String.valueOf((int) currentValue) : String.valueOf(currentValue));
    }
}