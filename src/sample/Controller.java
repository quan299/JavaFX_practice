package sample;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class Controller {
    @FXML
    private TextField num1;
    @FXML
    private TextField num2;
    @FXML private ListView<String> listActive;
    @FXML private ListView<String> listInactive;
    @FXML private ListView<String> listResults;
    @FXML private Label lblInfo;

    @FXML
    private void handleAdd() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " + " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid");
        }
    }

    @FXML
    private void handleSub() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " - " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid, only enter integer");
        }
    }


    @FXML
    private void handleMul() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " * " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid");
        }
    }


    @FXML
    private void handleDiv() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " / " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid");
        }
    }

    @FXML
    private void handleGreater() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " > " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid");
        }
    }

    @FXML
    private void handleLess() {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            listInactive.getItems().add(a + " < " + b);
        } catch (Exception e) {
            lblInfo.setText("Invalid");
        }
    }

    @FXML
    private void handleActivate() {
        String selected = listInactive.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listActive.getItems().add(selected);
            listInactive.getItems().remove(selected);
        }
    }


    @FXML
    private void handleDeactivate() {
        String selected = listActive.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listInactive.getItems().add(selected);
            listActive.getItems().remove(selected);
        }
    }

    @FXML
    private void handleCompute() {
        listResults.getItems().clear();
        for (String op : listActive.getItems()) {
            listResults.getItems().add(compute(op));
        }
    }

    @FXML
    private void handleSelectInactive() {
        String selected = listInactive.getSelectionModel().getSelectedItem();
        if (selected != null) {
            lblInfo.setText(compute(selected));
        }
    }
    private String compute(String op) {
        try {
            String[] parts = op.split(" ");
            double a = Double.parseDouble(parts[0]);
            String symbol = parts[1];
            double b = Double.parseDouble(parts[2]);

            return switch (symbol) {
                case "+" -> op + " = " + (a + b);
                case "-" -> op + " = " + (a - b);
                case "*" -> op + " = " + (a * b);
                case "/" -> b == 0 ? (op + " = undefined") : (op + " = " + (a / b));
                case ">" -> (a > b) ? (a + " is greater than " + b) : (a + " is not greater than " + b);
                case "<" -> (a < b) ? (a + " is less than " + b) : (a + " is not less than " + b);
                default -> "Invalid operation";
            };
        } catch (Exception e) {
            return "Error computing: " + op;
        }
    }
    @FXML
    private ComboBox<String> comboScreen;

    @FXML
    private void initialize() {
        comboScreen.getItems().addAll("Default", "Full Screen");
        comboScreen.setValue("Default");
    }
    @FXML
    private void handleScreenMode() {
        String selected = comboScreen.getValue();

        Stage stage = (Stage) comboScreen.getScene().getWindow();
        if ("Full Screen".equals(selected)) {
            stage.setFullScreen(true);
        } else {
            stage.setFullScreen(false);
        }
    }
}
