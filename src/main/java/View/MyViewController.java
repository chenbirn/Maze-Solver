package View;

import algorithms.mazeGenerators.Maze;
import algorithms.mazeGenerators.Position;
import algorithms.search.Solution;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ViewModel.MyViewModel;

public class MyViewController implements IView {
    private MyViewModel viewModel;

    @FXML
    private Label statusLabel;

    public void setViewModel(MyViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void onGenerateMazeClicked() {
        viewModel.generateMaze(10, 10);
        statusLabel.setText("Maze generated");
    }

    @Override
    public void displayMaze(Maze maze) {

    }

    @Override
    public void displaySolution(Solution solution) {

    }

    @Override
    public void updateCharacterPosition(Position position) {

    }

    @Override
    public void displayMessage(String message) {
        statusLabel.setText(message);
    }
}