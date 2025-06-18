package Model;

import algorithms.mazeGenerators.*;
import algorithms.search.*;

public interface IModel {
    void generateMaze(int rows, int cols);

    Maze getMaze();

    void solveMaze();

    Solution getSolution();

    void setPlayerPosition(int row, int col);

    Position getCharacterPosition();

    void saveMaze(String path);

    void loadMaze(String path);
}
