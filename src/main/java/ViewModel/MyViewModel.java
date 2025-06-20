package ViewModel;

import Model.IModel;
import Model.MovementDirection;
import algorithms.mazeGenerators.Maze;
import algorithms.mazeGenerators.Position;
import algorithms.search.Solution;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;
import java.util.List;

import java.util.Observable;
import java.util.Observer;

public class MyViewModel extends Observable implements Observer {

    private final IModel model;

    public MyViewModel(IModel model) {
        this.model = model;
        this.model.assignObserver(this);
    }

    @Override
    public void update(Observable o, Object arg) {
        setChanged();
        notifyObservers(arg);
    }

    public void generateMaze(int rows, int cols) {
        model.generateMaze(rows, cols);
    }

    public Position getPlayerPosition() {
        return model.getPlayerPosition();
    }

    public Position getGoalPosition() {
        return model.getGoalPosition();
    }

    public void setPlayerPosition(Position position) {
        model.setPlayerPosition(position);
    }

    public Solution getSolution() {
        return model.getSolution();
    }

    public Maze getMaze() {
        return model.getMaze();
    }

    public void movePlayer(KeyEvent keyEvent) {
        MovementDirection direction;
        switch (keyEvent.getCode()) {
            case NUMPAD2 -> direction = MovementDirection.UP;
            case NUMPAD8 -> direction = MovementDirection.DOWN;
            case NUMPAD4 -> direction = MovementDirection.LEFT;
            case NUMPAD6 -> direction = MovementDirection.RIGHT;
            case NUMPAD1 -> direction = MovementDirection.UP_LEFT;
            case NUMPAD3 -> direction = MovementDirection.UP_RIGHT;
            case NUMPAD7 -> direction = MovementDirection.DOWN_LEFT;
            case NUMPAD9 -> direction = MovementDirection.DOWN_RIGHT;
            default -> {
                return;
            }
        }
        model.updatePlayerLocation(direction);
    }

    public void solveMaze() {
        model.solveMaze();
    }

    public void loadMaze(String mazeName) {
        model.loadMaze(mazeName);
    }

    public void saveMaze(String name) {
        model.saveMaze(name);
    }
}