package View;

import algorithms.mazeGenerators.*;
import algorithms.search.*;
import javafx.event.ActionEvent;

public interface IView {

    void generateMaze();
    void solveMaze();

    void newButton(ActionEvent actionEvent);

    void generateButton(ActionEvent actionEvent);

    void saveButton(ActionEvent actionEvent);

    void propertiesButton(ActionEvent actionEvent);

    void helpButton(ActionEvent actionEvent);

    void aboutButton(ActionEvent actionEvent);

    void loadButton(ActionEvent actionEvent);

    void solveButton(ActionEvent actionEvent);

    void exitButton(ActionEvent actionEvent);

    void onGenerateMazeClicked();

    void onSolveMazeClicked();

    String getUpdatePlayerRow();

    String getUpdatePlayerCol();

    void setUpdatePlayerRow(int updatePlayerRow);

    void setUpdatePlayerCol(int updatePlayerCol);
}