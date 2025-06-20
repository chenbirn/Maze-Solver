package View;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import ViewModel.MyViewModel;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Observable;
import java.util.Observer;
import java.util.ResourceBundle;

public class MyViewController implements IView, Initializable, Observer {
    private MyViewModel viewModel;

    @FXML
    private Label statusLabel;
    public TextField textField_mazeRows;
    public TextField textField_mazeColumns;
    public MazeDisplayer mazeDisplayer;
    public Label playerRow;
    public Label playerCol;
    @FXML
    private VBox sizeSelectionPane;
    @FXML
    private StackPane displayerPane;
    @FXML
    private Rectangle blackOverlay;


    StringProperty updatePlayerRow = new SimpleStringProperty();
    StringProperty updatePlayerCol = new SimpleStringProperty();

    public void setViewModel(MyViewModel viewModel) {
        this.viewModel = viewModel;
        this.viewModel.addObserver(this);
    }

    public String getUpdatePlayerRow() {
        return updatePlayerRow.get();
    }

    public void setUpdatePlayerRow(int updatePlayerRow) {
        this.updatePlayerRow.set(updatePlayerRow + "");
    }

    public String getUpdatePlayerCol() {
        return updatePlayerCol.get();
    }

    public void setUpdatePlayerCol(int updatePlayerCol) {
        this.updatePlayerCol.set(updatePlayerCol + "");
    }

    @Override
    public void newButton(javafx.event.ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("MazeSize.fxml"));
            Parent root = loader.load();

            MazeSizeController dialogController = loader.getController();
            dialogController.setMainController(this);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("New Maze");
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void saveButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void loadButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void propertiesButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void helpButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void aboutButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void solveButton(javafx.event.ActionEvent actionEvent) {
    }

    @Override
    public void exitButton(javafx.event.ActionEvent actionEvent) {
    }

    public void onGenerateMazeClicked(int rows, int cols) {
        //pass generate to view model
        viewModel.generateMaze(rows, cols);

        //show status to user
        statusLabel.setText("Maze generated");
    }

    public void onSolveMazeClicked() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Solving maze...");
        alert.show();
        viewModel.solveMaze();
    }

    public void keyPressed(KeyEvent keyEvent) {
        viewModel.movePlayer(keyEvent);
        keyEvent.consume();
    }

    public void mouseClicked(MouseEvent mouseEvent) {
        mazeDisplayer.requestFocus();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
//        playerRow.textProperty().bind(updatePlayerRow);
//        playerCol.textProperty().bind(updatePlayerCol);
    }

    public void generateMaze(int rows, int cols) {
        viewModel.generateMaze(rows, cols);
    }

    public void solveMaze() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Solving maze...");
        alert.show();
        viewModel.solveMaze();
    }

    public void setPlayerPosition(int row, int col) {
        mazeDisplayer.setPlayerPosition(row, col);
        setUpdatePlayerRow(row);
        setUpdatePlayerCol(col);
    }

    public void setGoalPosition(int row, int col) {
        mazeDisplayer.setGoalPosition(row, col);
    }

    @Override
    public void update(Observable o, Object arg) {
        String change = (String) arg;
        switch (change) {
            case "maze generated" -> mazeGenerated();
            case "player moved" -> playerMoved();
            case "maze solved" -> mazeSolved();
            default -> System.out.println("Not implemented change: " + change);
        }
    }

    private void mazeGenerated() {
        mazeDisplayer.drawMaze(viewModel.getMaze().getGrid());
    }

    private void mazeSolved() {
        mazeDisplayer.setSolution(viewModel.getSolution());
    }

    private void playerMoved() {
        setPlayerPosition(viewModel.getPlayerPosition().getRowIndex(), viewModel.getPlayerPosition().getColumnIndex());
    }

    public void openFile(ActionEvent actionEvent) {
    }

    @FXML
    public void handleKeyPressed(KeyEvent event) {
        switch (event.getCode()) {
            case NUMPAD8, NUMPAD2, NUMPAD4, NUMPAD6, NUMPAD7, NUMPAD9, NUMPAD1, NUMPAD3 -> viewModel.movePlayer(event);
        }
    }


}