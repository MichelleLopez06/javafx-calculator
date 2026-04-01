package org.example.michellelopez4;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;

public class HelloController {

    @FXML
    private TextField operand1Field;

    @FXML
    private TextField operand2Field;

    @FXML
    private Label resultLabel;

    @FXML
    private void onButtonClicked(ActionEvent event) {

        System.out.println("Button clicked");

        Button clickedButton = (Button) event.getSource();
        String operator = clickedButton.getText();

        try {
            Double num1 = Double.parseDouble(operand1Field.getText());
            Double num2 = Double.parseDouble(operand2Field.getText());
            String result;

            switch (operator) {
                case "+":
                    result = num1 + " + " + num2 + " = " + (num1 + num2);
                    break;
                case "-":
                    result = num1 + " - " + num2 + " = " + (num1 - num2);
                    break;
                case "*":
                    result = num1 + " * " + num2 + " = " + (num1 * num2);
                    break;
                case "/":
                if (num2 == 0) {
                    result = "Error";
                } else {
                    double div =  num1 / num2;
                    result = num1 + " / " + " = " + div;
                }
                break;
                default:
                    result = "Invalid operation";
            }
            resultLabel.setText(result);
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number");
        }
    }
}