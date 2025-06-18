package View;

import algorithms.mazeGenerators.*;
import algorithms.search.*;

public interface IView {
    void displayMaze(Maze maze);

    void displaySolution(Solution solution);

    void updateCharacterPosition(Position position);

    void displayMessage(String message);
}

