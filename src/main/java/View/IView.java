package View;

import algorithms.mazeGenerators.*;
import algorithms.search.*;
import javafx.event.ActionEvent;

public interface IView {

    void generateMaze();
    void solveMaze();

    void onGenerateMazeClicked();

    void onSolveMazeClicked();

    String getUpdatePlayerRow();

    String getUpdatePlayerCol();

    void setUpdatePlayerRow(int updatePlayerRow);

    void setUpdatePlayerCol(int updatePlayerCol);
}