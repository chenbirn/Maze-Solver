package View;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class MazeSizeController {

    @FXML
    private TextField rowsField;

    @FXML
    private TextField colsField;

    private MyViewController mainController;

    public void setMainController(MyViewController controller) {
        this.mainController = controller;
    }

    @FXML
    private void generateButton() {
        try {
            int rows = Integer.parseInt(rowsField.getText());
            int cols = Integer.parseInt(colsField.getText());
            mainController.generateMaze(rows, cols);
            closeWindow();
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers");
        }
    }

    @FXML
    private void onCancel() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) rowsField.getScene().getWindow();
        stage.close();
    }
}
