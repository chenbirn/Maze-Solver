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

    public Position getPlayerPosition() { return model.getPlayerPosition(); }

    public void setPlayerPosition(Position position) { model.setPlayerPosition(position); }

    public Solution getSolution(){
        return model.getSolution();
    }

    public Maze getMaze(){
        return model.getMaze();
    }

    public void movePlayer(KeyEvent keyEvent) {
        MovementDirection direction;
        switch (keyEvent.getCode()) {
            case UP -> direction = MovementDirection.UP;
            case DOWN -> direction = MovementDirection.DOWN;
            case LEFT -> direction = MovementDirection.LEFT;
            case RIGHT -> direction = MovementDirection.RIGHT;
            default -> {
                return;
            }
        }
        model.updatePlayerLocation(direction);
    }

    public void solveMaze(){
        model.solveMaze();
    }

    public void loadMaze(String mazeName){
        model.loadMaze(mazeName);
    }

    public void saveMaze(String name){
        model.saveMaze(name);
    }
}