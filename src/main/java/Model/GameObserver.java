package Model;

import algorithms.mazeGenerators.Position;

public interface GameObserver {
    void onPlayerMoved(Position position);
}